package com.awesomecopilot.quartz;

import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.SimpleTrigger;
import org.quartz.TriggerBuilder;
import org.quartz.impl.StdSchedulerFactory;

public class MyScheduler {

	public static void main(String[] args) throws SchedulerException {
		JobDetail jobDetail = JobBuilder.newJob(Demo1.class)
				.withIdentity("copilot", "awesome-copilot") //确定某个任务的唯一标识
				.usingJobData("copilot", "三少爷")
				.usingJobData("666", 5.21F)
				.build();

		SimpleTrigger trigger = TriggerBuilder.newTrigger()
				.withIdentity("copilot", "awesome-copilot")
				.startNow()
				.withSchedule(SimpleScheduleBuilder.simpleSchedule()
						.withIntervalInSeconds(2)
						.repeatForever())
				.build();

		// SchedulerFactory
		SchedulerFactory factory = new StdSchedulerFactory();

		// Scheduler
		Scheduler scheduler = factory.getScheduler();

		// 绑定关系是1：N
		scheduler.scheduleJob(jobDetail, trigger);
		scheduler.start();
	}
}
