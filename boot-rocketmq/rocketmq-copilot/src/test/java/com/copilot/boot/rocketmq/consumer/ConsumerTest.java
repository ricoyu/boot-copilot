package com.copilot.boot.rocketmq.consumer;

import com.awesomecopilot.common.lang.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.MessageSelector;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyContext;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyStatus;
import org.apache.rocketmq.client.consumer.listener.ConsumeOrderlyContext;
import org.apache.rocketmq.client.consumer.listener.ConsumeOrderlyStatus;
import org.apache.rocketmq.client.consumer.listener.MessageListenerConcurrently;
import org.apache.rocketmq.client.consumer.listener.MessageListenerOrderly;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.common.consumer.ConsumeFromWhere;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.remoting.protocol.heartbeat.MessageModel;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static java.nio.charset.StandardCharsets.UTF_8;

@Slf4j
public class ConsumerTest {

	@Test
	public void testBalanceConsumer() throws MQClientException, InterruptedException {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("balance-consumer");
		consumer.setNamesrvAddr("localhost:9876");
		//默认就是集群消费模式
		consumer.setMessageModel(MessageModel.CLUSTERING);
		consumer.subscribe("test-topic", "*");
		consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_FIRST_OFFSET); //从最早的偏移量开始消费
		consumer.registerMessageListener(new MessageListenerConcurrently() {
			@Override
			public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
			                                                ConsumeConcurrentlyContext context) {
				try {
					log.info("本次消费:{}条消息", msgs.size());
					for (MessageExt msg : msgs) {
						log.info(msg.getTopic());
						log.info(msg.getMsgId());
						log.info(new String(msg.getBody(), UTF_8));
						String idenpotent = msg.getUserProperty("Idenpotent");
						log.info("idenpotent: {}", idenpotent);
					}
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				} catch (Exception e) {
					return ConsumeConcurrentlyStatus.RECONSUME_LATER;
				}
			}
		});
		consumer.start();
		Thread.currentThread().join();
	}

	public static void main(String[] args) throws MQClientException, InterruptedException {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("balance-consumer");
		consumer.setNamesrvAddr("localhost:9876");
		//默认就是集群消费模式
		consumer.setMessageModel(MessageModel.CLUSTERING);
		consumer.subscribe("test-topic", "*");
		consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_FIRST_OFFSET); //从最早的偏移量开始消费
		consumer.setPullBatchSize(100);
		consumer.setConsumeMessageBatchMaxSize(10);
		consumer.registerMessageListener(new MessageListenerConcurrently() {
			@Override
			public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
			                                                ConsumeConcurrentlyContext context) {
				log.info("本次消费:{}条消息", msgs.size());
				for (MessageExt msg : msgs) {
					log.info(msg.getTopic());
					log.info(msg.getMsgId());
					log.info(new String(msg.getBody(), UTF_8));
				}
				return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
			}
		});
		consumer.start();
		//Thread.currentThread().join();
	}

	@Test
	public void testRetry() throws InterruptedException {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("retry-consumer");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		try {
			consumer.subscribe("retry-topic", "*");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
				                                                ConsumeConcurrentlyContext context) {
					log.info("{} :收到 {} 条消息", DateUtils.format(new Date()), msgs.size());
					for (MessageExt msg : msgs) {
						log.info("--> {}", new String(msg.getBody(), UTF_8));
					}
					return ConsumeConcurrentlyStatus.RECONSUME_LATER;
				}
			});
			consumer.start();
			log.info("消费者已启动");
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		Thread.currentThread().join();
	}

	@Test
	public void testConcurrentlyConsume() throws MQClientException, InterruptedException {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("concurrent-consumer");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);

		consumer.subscribe("order-topic", "*");
		consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
		consumer.registerMessageListener(new MessageListenerConcurrently() {
			@Override
			public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
			                                                ConsumeConcurrentlyContext context) {
				for (MessageExt msg : msgs) {
					log.info("在主题 {}, queue {} 上收到消息: {}", msg.getTopic(), msg.getQueueId(), new String(msg.getBody(),
							UTF_8));
				}
				return ConsumeConcurrentlyStatus.RECONSUME_LATER;
			}
		});
		consumer.start();
		log.info("消费者已启动");
		Thread.currentThread().join();
	}

	@Test
	public void testOrderlyConsume() throws MQClientException, InterruptedException {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("concurrent-consumer");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);

		consumer.subscribe("order-topic", "*");
		consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
		//即只允许一个线程消费一个队列的消息
		consumer.registerMessageListener(new MessageListenerOrderly() {
			@Override
			public ConsumeOrderlyStatus consumeMessage(List<MessageExt> msgs, ConsumeOrderlyContext context) {
				for (MessageExt msg : msgs) {
					log.info("在主题 {}, queue {} 上收到消息: {}", msg.getTopic(), msg.getQueueId(), new String(msg.getBody(),
							UTF_8));
				}
				return ConsumeOrderlyStatus.SUSPEND_CURRENT_QUEUE_A_MOMENT;
			}
		});
		consumer.start();
		log.info("消费者已启动");
		Thread.currentThread().join();
	}

	@Test
	public void testSingleQueueOrderlyConsume() {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("orderly-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		AtomicInteger count = new AtomicInteger(0);
		try {
			consumer.subscribe("order_topic", "*");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerOrderly() {
				@Override
				public ConsumeOrderlyStatus consumeMessage(List<MessageExt> msgs, ConsumeOrderlyContext context) {
					for (MessageExt msg : msgs) {
						log.info("收到第{}条消息: [{}]", count.incrementAndGet(), new String(msg.getBody(), UTF_8));
					}
					return ConsumeOrderlyStatus.SUCCESS;
				}
			});
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		try {
			consumer.start();
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		log.info("消费者已启动...");
		try {
			Thread.currentThread().join();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testSingleQueueConcurrentlyConsume() {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("orderly-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		AtomicInteger count = new AtomicInteger(0);
		try {
			consumer.subscribe("order_topic", "*");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
				                                                ConsumeConcurrentlyContext context) {
					for (MessageExt msg : msgs) {
						log.info("收到第{}条消息: [{}]", count.incrementAndGet(), new String(msg.getBody(), UTF_8));
					}
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				}
			});
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		try {
			consumer.start();
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}
		log.info("消费者已启动...");
		try {
			Thread.currentThread().join();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testFilterByTag() throws InterruptedException {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("tag-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		try {
			consumer.subscribe("tag-topic", "A || D");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
				                                                ConsumeConcurrentlyContext context) {
					log.info("本次消费{}条消息", msgs.size());
					MessageExt msg = msgs.get(0);
					log.info("Tag: {}, Message: {}", msg.getTags(), new String(msg.getBody(), UTF_8));
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				}
			});
			consumer.start();
			log.info("消费者已启动");
		} catch (MQClientException e) {
			throw new RuntimeException(e);
		}

		Thread.currentThread().join();
	}

	@Test
	public void testFilterBySQL92() {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("sql92-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		try {
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.subscribe("sql92-topic", MessageSelector.bySql("""
					TAGS is not null and TAGS in ('tagA')
					and (a is not null and a in ('1','3', '5', '7', '9'))"""));
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs,
				                                                ConsumeConcurrentlyContext context) {
					log.info("收到{}条消息", msgs.size());
					for (MessageExt msg : msgs) {
						log.info("在Topic[{}], queue[{}]上收到消息[{}], 消息ID[{}], Tags[{}], 属性a[{}]", msg.getTopic(),
								msg.getQueueId(), new String(msg.getBody(), UTF_8), msg.getMsgId(), msg.getTags(),
								msg.getUserProperty("a"));
					}
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				}
			});
			consumer.start();
			log.info("消费者启动完成");
			Thread.currentThread().join();
		} catch (MQClientException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testConsumeDelayMsg() {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("delay-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		try {
			consumer.subscribe("delay-topic", "*");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs, ConsumeConcurrentlyContext context) {
					log.info("收到{}条消息", msgs.size());
					MessageExt msg = msgs.get(0);
					log.info("收到消息时间: {}, \nTopic: {}, \n消息体: {}",
							DateUtils.format(new Date()),
							msg.getTopic(),
							new String(msg.getBody(), UTF_8));
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				}
			});
			consumer.start();
			log.info("消费者启动成功");
		Thread.currentThread().join();
		} catch (MQClientException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testConsumeDelayMsg2() {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("delay-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		try {
			consumer.subscribe("delay-topic2", "*");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs, ConsumeConcurrentlyContext context) {
					log.info("收到{}条消息", msgs.size());
					MessageExt msg = msgs.get(0);
					log.info("收到消息时间: {}, \nstore-born时间差: {}\nTopic: {}, \n消息体: {}",
							DateUtils.format(new Date()),
							new Date().getTime() - msg.getStoreTimestamp(),
							msg.getTopic(),
							new String(msg.getBody(), UTF_8));
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				}
			});
			consumer.start();
			log.info("消费者启动成功");
		Thread.currentThread().join();
		} catch (MQClientException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	@Test
	public void testConsumeTransactionMsg() {
		DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("transaction-group");
		consumer.setNamesrvAddr("localhost:9876");
		consumer.setMessageModel(MessageModel.CLUSTERING);
		try {
			consumer.subscribe("transaction-topic", "*");
			consumer.setConsumeFromWhere(ConsumeFromWhere.CONSUME_FROM_LAST_OFFSET);
			consumer.registerMessageListener(new MessageListenerConcurrently() {
				@Override
				public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs, ConsumeConcurrentlyContext context) {
					log.info("收到{}条消息", msgs.size());
					log.info("收到消息: {}", new String(msgs.get(0).getBody()));
					log.info("begin 开启事务");
					log.info("UPDATE B SET BALANCE=BALANCE+100");
					log.info("COMMIT");
					return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
				}
			});
			consumer.start();
			log.info("消费者启动成功");
			Thread.currentThread().join();
		} catch (MQClientException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

}
