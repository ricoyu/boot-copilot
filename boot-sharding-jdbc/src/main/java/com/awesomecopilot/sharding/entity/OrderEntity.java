package com.awesomecopilot.sharding.entity;

import com.awesomecopilot.orm.entity.BaseEntityShowflake;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "t_order")
public class OrderEntity extends BaseEntityShowflake {

	//// 覆盖父类的getId方法，并添加注解
	//@Id
	//@GeneratedValue(generator = "snowflake-id")
	//@GenericGenerator(name = "snowflake-id", type = CopilotSnowflakeIdGenerator.class)
	//private Long id;

	/**
	 * 默认映射的数据库字段类型为TIMESTAMP
	 */
	//@Column(name = "CREATE_TIME", columnDefinition = "DATETIME", nullable = false, length = 19)
	//private LocalDateTime createTime;
	//
	//@Column(name = "UPDATE_TIME", columnDefinition = "DATETIME", nullable = false, length = 19)
	//private LocalDateTime updateTime;

	@Column(name = "user_id", nullable = false)
	private Integer userId;

	@Column(name = "commodity_code", nullable = false, length = 50)
	private String commodityCode;

	@Column(nullable = false)
	private Integer count;

	@Column(nullable = false)
	private Integer money;

	@Column(nullable = false)
	private Integer status;
}