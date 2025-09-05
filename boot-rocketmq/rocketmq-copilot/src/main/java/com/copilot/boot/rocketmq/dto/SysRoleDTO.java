package com.copilot.boot.rocketmq.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SysRoleDTO {

	private Integer id;

	private String roleCode;

	private String roleDescription;

	//private List<String> permissions;

	private String creater;

	private LocalDateTime createTime;

	private String updater;

	private LocalDateTime updateTime;
}
