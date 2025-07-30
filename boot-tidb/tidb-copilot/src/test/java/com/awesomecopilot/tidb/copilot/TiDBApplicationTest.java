package com.awesomecopilot.tidb.copilot;

import com.awesomecopilot.common.lang.vo.Page;
import com.awesomecopilot.orm.dao.CriteriaOperations;
import com.awesomecopilot.orm.dao.EntityOperations;
import com.awesomecopilot.orm.dao.SQLOperations;
import com.awesomecopilot.orm.vo.PageResult;
import com.awesomecopilot.tidb.copilot.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.awesomecopilot.json.jackson.JacksonUtils.toPrettyJson;
import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class TiDBApplicationTest {

	@Autowired
	private EntityOperations entityOperations;

	@Autowired
	private CriteriaOperations criteriaOperations;

	@Autowired
	private SQLOperations sqlOperations;

	@Test
	public void testGetById() {
		Employee employee = entityOperations.get(Employee.class, 1);
		assertThat(employee.getFullName()).isEqualTo("Matthew Walker");
	}

	@Test
	public void testPaging() {
		PageResult<Employee> pageResult = criteriaOperations.query(Employee.class)
				.eq("username", "michael66")
				.ge("salary", BigDecimal.valueOf(7111.21))
				.isNotNull("gender")
				.notEq("fullName", "Latoya Williams")
				.in("age", 38, 42, 43, 52)
				.findPage(2, 10);
		List<Employee> employees = pageResult.getData();
		Page page = pageResult.getPage();
		System.out.println(toPrettyJson(page));
		assertThat(employees.size()).isEqualTo(10);
		boolean michael66Exists = false;
		for (Employee employee : employees) {
			if ("michael66".equals(employee.getUsername())) {
				michael66Exists = true;
			}
		}
		Assertions.assertTrue(michael66Exists);
		employees.forEach(System.out::println);
	}

	@Test
	public void testBetweenPaging() {
		PageResult<Object> pageResult = criteriaOperations.query(Employee.class)
				.between("salary", 10000, 20000)
				.desc("salary")
				.findPage(2, 10);
		assertThat(pageResult.getPage().getTotalCount()).isEqualTo(4166618);
		pageResult.getData().forEach(System.out::println);
	}
}
