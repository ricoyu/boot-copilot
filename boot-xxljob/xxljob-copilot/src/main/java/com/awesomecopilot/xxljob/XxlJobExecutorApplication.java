package com.awesomecopilot.xxljob;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * XXL-JOB执行器
 * <p/>
 * Copyright: Copyright (c) 2025-09-04 18:33
 * <p/>
 * Company: Sexy Uncle Inc.
 * <p/>

 * @author Rico Yu  ricoyu520@gmail.com
 * @version 1.0
 */
@SpringBootApplication
@EnableScheduling
public class XxlJobExecutorApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(XxlJobExecutorApplication.class, args);
	}
}
