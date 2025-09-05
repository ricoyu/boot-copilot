package com.copilot.boot.rocketmq.config;

import com.awesomecopilot.orm.dao.JpaDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthConfig {

	@Bean
	public JpaDao jpaDao() {
		return new JpaDao();
	}
}
