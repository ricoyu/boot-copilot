package com.copilot.boot.auth.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SysPermissionDTO {

	private Integer id;

	private String code;

	private String creater;

	private LocalDateTime createTime;

	private String updater;

	private LocalDateTime updateTime;
}
