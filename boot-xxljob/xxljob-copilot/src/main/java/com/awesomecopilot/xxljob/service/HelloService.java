package com.awesomecopilot.xxljob.service;

import com.awesomecopilot.common.lang.utils.DateUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class HelloService {

	public void methodA() {
		System.out.println("执行methodA方法 " + DateUtils.format(new Date()));
	}

	public void methodB() {
		System.out.println("执行methodB方法 " + DateUtils.format(new Date()));
	}
}
