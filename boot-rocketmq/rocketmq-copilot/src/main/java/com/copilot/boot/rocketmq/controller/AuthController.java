package com.copilot.boot.rocketmq.controller;

import com.awesomecopilot.common.lang.vo.Result;
import com.awesomecopilot.common.lang.vo.Results;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@PreAuthorize("hasAuthority('user:read')")
	@GetMapping("hello")
	public Result hello() {
		return Results.success().data("hello").build();
	}
}
