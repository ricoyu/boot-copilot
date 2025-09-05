package com.copilot.boot.rocketmq.producer;

import com.awesomecopilot.common.lang.concurrent.CopilotExecutors;
import com.awesomecopilot.common.lang.concurrent.Policy;
import com.awesomecopilot.common.lang.constants.RocketMQ5DelayLevels;
import com.awesomecopilot.common.lang.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.MessageQueueSelector;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.client.producer.SendStatus;
import org.apache.rocketmq.client.producer.TransactionListener;
import org.apache.rocketmq.client.producer.TransactionMQProducer;
import org.apache.rocketmq.client.producer.TransactionSendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.common.message.MessageQueue;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadPoolExecutor;

import static com.awesomecopilot.common.lang.utils.DateUtils.format;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.concurrent.TimeUnit.SECONDS;

@Slf4j
public class ProducerTest {

	/**
	 * 同步发送消息
	 *
	 * @throws Exception
	 */
	@Test
	public void testSyncSend() throws Exception {
		DefaultMQProducer producer = new DefaultMQProducer("test-group");
		producer.setNamesrvAddr("localhost:9876");
		producer.start();
		log.info("生产者已启动");
		for (int i = 0; i < 10; i++) {
			Message message = new Message("order-topic", "tagA" + i, ("hello world" + i).getBytes());
			SendResult result = producer.send(message);
			//通过sendResult检查消息是否成功送达
			log.info("发送结果: {}", result);
		}
		Thread.currentThread().join();
		producer.shutdown();
	}

	/**
	 * 同步发送消息
	 *
	 * @throws Exception
	 */
	@Test
	public void testSendWithHeader() throws Exception {
		DefaultMQProducer producer = new DefaultMQProducer("test-group");
		producer.setNamesrvAddr("localhost:9876");
		producer.start();
		log.info("生产者已启动");
		for (int i = 0; i < 10; i++) {
			Message message = new Message("order-topic", "tagA" + i, ("hello world" + i).getBytes());
			message.putUserProperty("Idenpotent", UUID.randomUUID().toString().replaceAll("-", ""));
			SendResult result = producer.send(message);
			//通过sendResult检查消息是否成功送达
			log.info("发送结果: {}", result);
		}
		Thread.currentThread().join();
		producer.shutdown();
	}

	/**
	 * 异步发送消息
	 */
	@Test
	public void testAsyncSend() throws Exception {
		DefaultMQProducer producer = new DefaultMQProducer("test-group2");
		producer.setNamesrvAddr("localhost:9876");
		producer.start();
		for (int i = 0; i < 1000; i++) {
			Message message = new Message("concurrent-topic", "tagA", ("hello world" + i).getBytes());
			producer.send(message, new SendCallback() {
				@Override
				public void onSuccess(SendResult sendResult) {
					System.out.println(sendResult);
				}

				@Override
				public void onException(Throwable e) {
					e.printStackTrace();
				}
			});
		}
		SECONDS.sleep(2);
		producer.shutdown();
	}

	@Test
	public void testSendOneway() throws Exception {
		DefaultMQProducer producer = new DefaultMQProducer("test-group2");
		producer.setNamesrvAddr("192.168.100.101:9876;192.168.100.102:9876");
		producer.start();
		for (int i = 1000; i < 2000; i++) {
			Message message = new Message("test-topic", "tagA", ("hello world" + i).getBytes());
			producer.sendOneway(message);
		}
		SECONDS.sleep(2);
		producer.shutdown();
	}

	@Test
	public void testSendSelectQueue() throws Exception {
		DefaultMQProducer producer = new DefaultMQProducer("test-group2");
		producer.setNamesrvAddr("localhost:9876");
		producer.setSendMsgTimeout(5000);
		producer.start();
		for (int i = 1000; i < 2000; i++) {
			Message message = new Message("test-topic", "tagA", "msg_key", ("hello world" + i).getBytes());
			producer.send(message, (mqs, msg, arg) -> {
				// 这里是选择逻辑，例如根据arg选择队列
				Integer index = (Integer) arg;
				return mqs.get(index % mqs.size());
			}, i);
		}
		SECONDS.sleep(2);
		producer.shutdown();
	}

	@Test
	public void testSendDelayedMsg() throws MQBrokerException, RemotingException, InterruptedException,
			MQClientException {
		DefaultMQProducer producer = new DefaultMQProducer("test-group2");
		producer.setNamesrvAddr("localhost:9876");
		producer.setSendMsgTimeout(5000);
		producer.start();

		Message msg = new Message("delay-topic", ("hello delayed msg" + DateUtils.format(new Date())).getBytes());
		//messageDelayLevel有 1s 5s 10s 30s 1m 2m 3m 4m 5m 6m 7m 8m 9m 10m 20m 30m 1h 2h
		msg.setDelayTimeLevel(RocketMQ5DelayLevels.THIRTY_SECONDS);
		msg.setDelayTimeSec(18);
		SendResult sendResult = producer.send(msg);
		log.info("Send result: {}", sendResult);
	}

	@Test
	public void testSendDelayedMsg2() throws MQBrokerException, RemotingException, InterruptedException,
			MQClientException {
		DefaultMQProducer producer = new DefaultMQProducer("test-group2");
		producer.setNamesrvAddr("localhost:9876");
		producer.setSendMsgTimeout(5000);
		producer.start();

		Message msg = new Message("delay-topic2", ("hello delayed msg" + DateUtils.format(new Date())).getBytes());
		//messageDelayLevel有 1s 5s 10s 30s 1m 2m 3m 4m 5m 6m 7m 8m 9m 10m 20m 30m 1h 2h
		//msg.setDelayTimeLevel(RocketMQ5DelayLevels.THIRTY_SECONDS);
		msg.setDelayTimeSec(18);
		SendResult sendResult = producer.send(msg);
		log.info("Send result: {}", sendResult);
	}

	@Test
	public void testSendRetryMsg() throws MQBrokerException, RemotingException, InterruptedException,
			MQClientException {
		DefaultMQProducer producer = new DefaultMQProducer("test-group2");
		producer.setNamesrvAddr("localhost:9876");
		producer.setSendMsgTimeout(5000);
		producer.start();

		producer.send(new Message("retry-topic", "hello retry msg".getBytes()));
		log.info("发送成功");
	}

	@Test
	public void testSyncSendSelectQueue() throws MQClientException, MQBrokerException, RemotingException,
			InterruptedException {
		DefaultMQProducer producer = new DefaultMQProducer("order-group");
		producer.setNamesrvAddr("localhost:9876");
		producer.start();
		log.info("生产者启动完成");
		for (int i = 0; i < 10; i++) {
			Message message = new Message("order-topic", "tagA", "orderId_" + i, ("hello world" + i).getBytes());
			producer.send(message, new MessageQueueSelector() {
						@Override
						public MessageQueue select(List<MessageQueue> mqs, Message msg, Object arg) {
							return mqs.get(0);
						}
					},
					i);
		}
		producer.shutdown();
		Thread.currentThread().join();
	}

	@Test
	public void testSend2SingleQueue() {
		DefaultMQProducer producer = new DefaultMQProducer("single-queue");
		producer.setNamesrvAddr("localhost:9876");
		try {
			producer.start();
			log.info("生产者成功启动");
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		for (int i = 0; i < 10; i++) {
			Message message = new Message("order_topic", "tagA", "orderId_" + i, ("hello world" + i).getBytes());
			try {
				SendResult result = producer.send(message);
				log.info("第{}条消息发送结果: {}", i, result);
			} catch (MQClientException e) {
				throw new RuntimeException(e);
			} catch (RemotingException e) {
				throw new RuntimeException(e);
			} catch (MQBrokerException e) {
				throw new RuntimeException(e);
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
		}
		log.info("发送完毕");
		try {
			Thread.currentThread().join();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testSendBatch() {
		DefaultMQProducer producer = new DefaultMQProducer("batch-group");
		producer.setNamesrvAddr("localhost:9876");
		try {
			producer.start();
			log.info("生产者成功启动");
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		List<Message> messages = new ArrayList<>();
		for (int i = 0; i < 100; i++) {
			/*
			 * 必须是相同的topic, 否则会报错
			 * messages的数据不能超过4M, 否则会报错
			 * 这里messages中的数据只会进入Topic的一个Queue
			 */
			Message message = new Message("batch-topic", "tagA", "orderId_" + i, ("hello world" + i).getBytes());
			messages.add(message);
		}
		try {
			SendResult result = producer.send(messages);
			log.info("成功发送批量消息: {}", result);
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		} catch (RemotingException e) {
			throw new RuntimeException(e);
		} catch (MQBrokerException e) {
			throw new RuntimeException(e);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testSendWithTag() {
		DefaultMQProducer producer = new DefaultMQProducer("tag-group");
		producer.setNamesrvAddr("localhost:9876");
		try {
			producer.start();
			log.info("生产者启动成功");
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		String[] tags = new String[]{"A", "B", "C", "D", "E", "F", "G"};
		Random random = new Random();

		for (int i = 0; i < 10; i++) {
			Message message =
					new Message("tag-topic", tags[random.nextInt(tags.length)], "orderId_" + i,
							("hello world" + i).getBytes());
			try {
				SendResult result = producer.send(message);
				log.info("第{}条消息发送结果: {}", i, result);
			} catch (MQClientException | MQBrokerException | InterruptedException e) {
				throw new RuntimeException(e);
			} catch (RemotingException e) {
				throw new RuntimeException(e);
			}
		}
		log.info("发送完毕");
	}

	@Test
	public void testSendSQL92() {
		DefaultMQProducer producer = new DefaultMQProducer("sql92-group");
		producer.setNamesrvAddr("localhost:9876");
		try {
			producer.start();
			log.info("生产者启动成功");
			for (int i = 0; i < 10; i++) {
				Message message = new Message("sql92-topic", "tagA", "orderId_" + i, ("hello world" + i).getBytes());
				message.putUserProperty("a", String.valueOf(i));
				SendResult result = producer.send(message);
				System.out.println(result);
			}
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		} catch (MQBrokerException e) {
			throw new RuntimeException(e);
		} catch (RemotingException e) {
			throw new RuntimeException(e);
		}
		log.info("发送完毕");
	}


	/**
	 * 测试事务消息功能
	 * <p>
	 * 分布式事务场景: 用户A向用户B转账100元, 用户A在A系统, 用户B在B系统
	 * 该方法用于验证事务消息的发送和处理逻辑是否正确
	 *
	 * @since 1.0
	 */
	@Test
	public void testSendTransactionMsg() {
		TransactionListener transactionListener = new TransactionListenerImpl();
		TransactionMQProducer producer = new TransactionMQProducer("transaction-group");
		producer.setNamesrvAddr("localhost:9876");
		producer.setTransactionListener(transactionListener);
		ThreadPoolExecutor pool = CopilotExecutors.of("transaction-pool")
				.corePoolSize(2)
				.maxPoolSize(5)
				.keepAliveTime(100, SECONDS)
				.queueSize(2000)
				.rejectPolicy(Policy.CALLER_RUNS)
				.build();
		producer.setExecutorService(pool);
		try {
			producer.start();
			log.info("生产者启动成功");

			Message msg = new Message("transaction-topic", null, "用户A向用户B系统转账100元".getBytes(UTF_8));
			TransactionSendResult sendResult = producer.sendMessageInTransaction(msg, null);
			if (sendResult.getSendStatus() == SendStatus.SEND_OK) {
				log.info("发送半事务消息成功: {}", format(new Date()));
			}else {
				log.info("发送半事务消息失败");
			}
			Thread.currentThread().join();
		} catch (MQClientException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}


	/**
	 * 批量发送消息时, 如果消息大小超过了4M, 会自动进行分批发送
	 */
	@Test
	public void testSplitBatch() throws
			MQClientException, InterruptedException, MQBrokerException, RemotingException {
		// 实例化消息生产者Producer
		DefaultMQProducer producer = new DefaultMQProducer("BatchProducer");
		// 设置NameServer的地址
		producer.setNamesrvAddr("127.0.0.1:9876");
		// 启动Producer实例
		producer.start();
		String topic = "BatchTest";
		//使用List组装
		List<Message> messages = new ArrayList<>(1000 * 1000);
		//100万元素的数组
		for (int i = 0; i < 1000 * 1000; i++) {
			messages.add(new Message(topic, "Tag", "OrderID" + i, ("Hello world " + i).getBytes()));
		}
		//把大的消息分裂成若干个小的消息（1M左右）
		ListSplitter splitter = new ListSplitter(messages);
		while (splitter.hasNext()) {
			List<Message> listItem = splitter.next();
			Thread.sleep(100);
			producer.send(listItem);
		}
		// 如果不再发送消息，关闭Producer实例。
		producer.shutdown();
		System.out.printf("Consumer Started.%n");
	}
}

class ListSplitter implements Iterator<List<Message>> {
	private int sizeLimit = 1000 * 1000;//1M
	private final List<Message> messages; // 是要被分割的原始List<Message>对象。
	private int currIndex; //是当前子List<Message>对象起始位置的下标。

	public ListSplitter(List<Message> messages) {
		this.messages = messages;
	}

	@Override
	public boolean hasNext() {
		return currIndex < messages.size();
	}

	@Override
	public List<Message> next() {
		int nextIndex = currIndex;
		int totalSize = 0;
		for (; nextIndex < messages.size(); nextIndex++) {
			Message message = messages.get(nextIndex);
			int tmpSize = message.getTopic().length() + message.getBody().length;
			Map<String, String> properties = message.getProperties();
			//把属性也要算进去
			for (Map.Entry<String, String> entry : properties.entrySet()) {
				tmpSize += entry.getKey().length() + entry.getValue().length();
			}
			tmpSize = tmpSize + 20; // 增加日志的开销20字节
			if (tmpSize > sizeLimit) {
				if (nextIndex - currIndex == 0) {//单个消息超过了最大的限制（1M），否则会阻塞进程
					nextIndex++; //假如下一个子列表没有元素,则添加这个子列表然后退出循环,否则退出循环
				}
				break;
			}
			if (tmpSize + totalSize > sizeLimit) {
				break;
			} else {
				totalSize += tmpSize;
			}
		}
		List<Message> subList = messages.subList(currIndex, nextIndex);
		currIndex = nextIndex;
		return subList;
	}
}
