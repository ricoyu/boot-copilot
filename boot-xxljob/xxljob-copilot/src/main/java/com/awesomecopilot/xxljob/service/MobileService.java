package com.awesomecopilot.xxljob.service;

import com.awesomecopilot.orm.dao.EntityOperations;
import com.awesomecopilot.xxljob.entity.UserMobilePlan;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

import static com.awesomecopilot.common.lang.utils.DateUtils.format;
import static java.util.concurrent.TimeUnit.MILLISECONDS;


@Slf4j
@Service
public class MobileService {

	@Autowired
	private EntityOperations entityOperations;

	@XxlJob("sendMsgHandler")
	public void sendMsgHandler() {
		int actualTotal = 0;
		int shardIndex = XxlJobHelper.getShardIndex();
		int shardTotal = XxlJobHelper.getShardTotal();
		log.info("分片总数: {}, 分片索引: {}", shardTotal, shardIndex);
		List<UserMobilePlan> mobilePlans = entityOperations.findAll(UserMobilePlan.class);
		log.info("任务开始时间: {}, 处理任务数量: {}", format(new Date()), mobilePlans.size());
		long startTime = System.currentTimeMillis();
		for (UserMobilePlan mobilePlan : mobilePlans) {
			//模拟发短信动作
			try {
				if (mobilePlan.getId() % shardTotal == shardIndex) {
					actualTotal++;
					MILLISECONDS.sleep(10);
				}
			} catch (InterruptedException e) {
				log.error("", e);
			}
		}
		log.info("本执行器实际执行任务: {}条", actualTotal);
		log.info("任务结束时间: {}", format(new Date()));
		log.info("任务耗时: {}", System.currentTimeMillis() - startTime);
	}
}
