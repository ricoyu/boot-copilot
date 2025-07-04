package com.awesomecopilot.sharding;

import com.awesomecopilot.orm.dao.EntityOperations;
import com.awesomecopilot.sharding.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
public class ShardingSphereJdbcTableApplicationTests {

	@Autowired
	private EntityOperations entityOperations;

	@Autowired
	private Environment env;

	@Test
	@Transactional
	public void testInsert() {
		User user = new User();
		user.setUsername("admin");
		user.setPassword("123456");
		user.setPhone("13912345678");
		entityOperations.persist(user);
		entityOperations.flush();
		System.out.println(user.getId());
	}

	@Test
	public void printConfig() {
		System.out.println("db1.url: " + env.getProperty("spring.shardingsphere.datasource.db1.jdbc-url"));
		System.out.println("db2.url: " + env.getProperty("spring.shardingsphere.datasource.db2.jdbc-url"));
		System.out.println("users.actual-data-nodes: " + env.getProperty("spring.shardingsphere.rules.sharding.tables.users.actual-data-nodes"));
	}
}
