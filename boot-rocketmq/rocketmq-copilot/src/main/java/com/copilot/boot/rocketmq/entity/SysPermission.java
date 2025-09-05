package com.copilot.boot.rocketmq.entity;

import com.awesomecopilot.orm.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "sys_permission")
public class SysPermission extends BaseEntity {

	@Column(name = "code", length = 20)
	private String code;

	@Column(name = "create_user", length = 50)
	private String createUser;

	@Column(name = "update_user", length = 50)
	private String updateUser;
}