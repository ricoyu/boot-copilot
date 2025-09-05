package com.awesomecopilot.xxljob.jobs;

import com.awesomecopilot.common.lang.utils.DateUtils;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class SimpleXxlJob {

	@XxlJob("firstSimpleJob")
	public ReturnT<String> execute(String param) {
		log.info("Xxl-Job执行时间: {}, param: {}", DateUtils.format(new Date()), param);
		return new ReturnT<>("Xxl-Job执行成功");
	}
}
