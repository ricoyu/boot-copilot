package com.copilot.boot.poem.config;

import com.awesomecopilot.orm.dao.JpaDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PoemAppConfig {


	@Bean
	public JpaDao jpaDao() {
		return new JpaDao();
	}
}
