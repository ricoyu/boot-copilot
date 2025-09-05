package com.awesomecopilot.springai;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.deepseek.DeepSeekAssistantMessage;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.DeepSeekChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.util.Arrays;

@SpringBootTest
public class DeepSeekTest {

	@Test
	public void testHelloDeepSeek(@Autowired DeepSeekChatModel model) {
		String response = model.call("你好, 你是谁?");
		System.out.println(response);
	}

	@Test
	public void testHelloDeepSeekPrompt(@Autowired DeepSeekChatModel model) {
		Prompt prompt = new Prompt("解释下量子力学是怎么回事？");
		ChatResponse response = model.call(prompt);
		DeepSeekAssistantMessage message = (DeepSeekAssistantMessage) response.getResult().getOutput();
		System.out.println(message.getReasoningContent());
		System.out.println(message.getText());
	}

	@Test
	public void testStream(@Autowired DeepSeekChatModel model) {
		Flux<String> stream = model.stream("你好, 你是谁?");
		/*
		 * Reactive 流（Flux）在被订阅后才会开始发射数据，但默认情况下，subscribe()方法是异步执行的。
		 * 如果你的测试方法在订阅后立即结束（没有等待异步操作完成），就可能看不到任何输出。
		 */
		//stream.subscribe(System.out::println); //看不到任何输出
		/*
		 * toIterable().forEach(...)之所以能工作，是因为它会阻塞当前线程，直到所有数据接收完毕，而subscribe()是异步非阻塞的。
		 */
		stream.toIterable().forEach(System.out::println);
	}

	@Test
	public void testTemperature(@Autowired DeepSeekChatModel model) {
		DeepSeekChatOptions options = DeepSeekChatOptions.builder().temperature(2.0d).build();
		ChatResponse response = model.call(new Prompt("请写一句诗描绘仲夏夜的金鸡湖畔", options));
		System.out.println(response.getResult().getOutput().getText());
	}


	@Test
	public void testSelectModel(@Autowired DeepSeekChatModel model) {
		DeepSeekChatOptions options =
				DeepSeekChatOptions.builder().model("deepseek-reasoner").temperature(2.0d).build();
		ChatResponse response = model.call(new Prompt("请写一句诗描绘我那突然变得积极向上, 努力学习, 每天主动完成当日份作业的儿子", options));
		System.out.println(response.getResult().getOutput().getText());
	}

	@Test
	public void testMaxTokens(@Autowired DeepSeekChatModel model) {
		DeepSeekChatOptions options = DeepSeekChatOptions.builder()
				.model("deepseek-chat")
				.maxTokens(30)
				.temperature(0.1d)
				.build();
		ChatResponse response = model.call(new Prompt("请写一句诗描绘仲夏夜的金鸡湖畔", options));
		System.out.println(response.getResult().getOutput().getText());
	}

	@Test
	public void testStop(@Autowired DeepSeekChatModel model) {
		DeepSeekChatOptions options = DeepSeekChatOptions.builder()
				.model("deepseek-chat")
				.stop(Arrays.asList("\n", ",", "政治", "最后再总结一下"))
				.temperature(2.0d)
				.build();
		ChatResponse response = model.call(new Prompt("请写一句诗描绘仲夏夜的金鸡湖畔", options));
		System.out.println(response.getResult().getOutput().getText());
	}
}
