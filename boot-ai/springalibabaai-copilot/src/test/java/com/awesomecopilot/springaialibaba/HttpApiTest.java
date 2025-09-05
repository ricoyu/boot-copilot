package com.awesomecopilot.springaialibaba;

import com.awesomecopilot.json.jsonpath.JsonPathUtils;
import com.awesomecopilot.networking.utils.HttpUtils;
import org.junit.jupiter.api.Test;

import java.util.List;

public class HttpApiTest {

	@Test
	public void testDeepseek() {
		String json = HttpUtils.post("https://api.deepseek.com/chat/completions")
				.addHeader("Content-Type", "application/json")
				.bearerAuth("sk-23df15c0a99a4874855ab3793f4fa2cd")
				.body("""
						{
						        "model": "deepseek-chat",
						        "messages": [
						          {"role": "system", "content": "You are a helpful assistant."},
						          {"role": "user", "content": "Hello!"}
						        ],
						        "stream": false
						      }""")
				.request();
		System.out.println(json);
	}

	@Test
	public void testListModels() {
		String models = HttpUtils.get("https://api.deepseek.com/models")
				.addHeader("Accept", "application/json")
				.bearerAuth("sk-23df15c0a99a4874855ab3793f4fa2cd")
				.request();

		//System.out.println( models);
		List<String> modelNames = JsonPathUtils.readListNode(models, "$.data[*].id");
		modelNames.forEach(System.out::println);
	}
}
