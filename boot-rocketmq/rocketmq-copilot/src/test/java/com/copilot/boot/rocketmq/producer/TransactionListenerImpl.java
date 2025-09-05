package com.copilot.boot.rocketmq.producer;

import com.awesomecopilot.common.lang.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.LocalTransactionState;
import org.apache.rocketmq.client.producer.TransactionListener;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.common.message.MessageExt;

import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

import static com.awesomecopilot.common.lang.utils.DateUtils.format;

@Slf4j
public class TransactionListenerImpl implements TransactionListener {

	private AtomicInteger counter = new AtomicInteger(0);

	/**
	 * 执行本地事务, 即执行SQL语句
	 * @param msg Half(prepare) message
	 * @param arg Custom business parameter
	 * @return
	 */
	@Override
	public LocalTransactionState executeLocalTransaction(Message msg, Object arg) {
		String transactionId = msg.getTransactionId(); //真正业务处理的时候可以把transactionId和事务执行成功与否关联起来放Redis, 方便后续事务回查
		log.info("begin 本地事务开始, 事务ID: {}", transactionId);
		log.info("UPDATE A SET BALANCE=BALANCE-100 更新A账户...(A账户扣减100元): {}", DateUtils.format(new Date()));
		log.info("commit 本地事务提交");
		/*
		 * 在发送完半事务消息后, 消费端此时是看不到的
		 * 只有此处返回COMMIT_MESSAGE后消息才会被投递到消费者那边
		 */
		//return LocalTransactionState.COMMIT_MESSAGE; //这里本地事务执行成功了
		//return LocalTransactionState.ROLLBACK_MESSAGE; //这里本地事务执行成功了
		return LocalTransactionState.UNKNOW; //这里本地事务需要等待其他的操作(比如人脸识别的结果)
	}

	/**
	 * 事务回查, 默认是60s检查一次
	 * 当上面这个方法返回LocalTransactionState.UNKNOW时, Broker会回查发送方的事务状态
	 * 如果executeLocalTransaction返回了COMMIT_MESSAGE或者ROLLBACK_MESSAGE就不会走到回查事务方法
	 * @param msg Check message
	 * @return
	 */
	@Override
	public LocalTransactionState checkLocalTransaction(MessageExt msg) {
		String transactionId = msg.getTransactionId();
		log.info("事务回查 {}, 事务ID: {}", format(new Date()), transactionId);
		//建设检测到本地事务已经成功提交
		//TODO 检测到本地事务已经成功提交
		//log.info("事务回查, 执行本地事务成功, 确认消息");
		//return LocalTransactionState.COMMIT_MESSAGE;

		int count = counter.getAndIncrement();
		if (count > 3) {
			log.info("事务回查, 执行本地事务成功, 确认消息");
			return LocalTransactionState.COMMIT_MESSAGE;
		} else {
			log.info("事务回查, 本地事务状态未知");
			return LocalTransactionState.UNKNOW;
		}
	}
}
