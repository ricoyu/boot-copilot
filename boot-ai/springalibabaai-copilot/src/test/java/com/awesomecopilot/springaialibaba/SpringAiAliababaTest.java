package com.awesomecopilot.springaialibaba;

import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioTranscriptionModel;
import com.alibaba.cloud.ai.dashscope.audio.DashScopeAudioTranscriptionOptions;
import com.alibaba.cloud.ai.dashscope.audio.DashScopeSpeechSynthesisModel;
import com.alibaba.cloud.ai.dashscope.audio.DashScopeSpeechSynthesisOptions;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisPrompt;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisResponse;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageModel;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions;
import com.awesomecopilot.common.lang.utils.IOUtils;
import org.junit.jupiter.api.Test;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ByteArrayResource;

import java.nio.ByteBuffer;

@SpringBootTest
public class SpringAiAliababaTest {

	@Test
	public void testHelloDeepSeek(@Autowired DashScopeChatModel model) {
		String response = model.call("你好, 你是谁?");
		System.out.println(response);
	}

	@Test
	public void testText2Img(@Autowired DashScopeImageModel model) {
		DashScopeImageOptions options = DashScopeImageOptions.builder()
				.withModel("wan2.2-t2i-flash")
				.build();
		ImageResponse response = model.call(new ImagePrompt("程序员三少爷", options));
		String url = response.getResult().getOutput().getUrl();
		System.out.println(url);
	}

	@Test
	public void testText2Audio(@Autowired DashScopeSpeechSynthesisModel model) {
		DashScopeSpeechSynthesisOptions options = DashScopeSpeechSynthesisOptions.builder()
				.voice("longyuan_v2")
				.volume(100)
				.model("sambert-zhiqi-v1")
				.build();
		SpeechSynthesisResponse response = model.call(new SpeechSynthesisPrompt("大家好, 我是帅气的三少爷, 我有老面皮儿子叫俞希哲, 他今天跟我打街头霸王输多了就哭了, 非要我防水让他", options));
		ByteBuffer audio = response.getResult().getOutput().getAudio();
		byte[] bytes = audio.array();
		String filename = System.getProperty("user.home") + "\\output.mp3";
		//IOUtils.deleteFile( filename)
		IOUtils.write(filename, bytes, true);
	}

	@Test
	public void testAudio2Text(@Autowired DashScopeAudioTranscriptionModel model) {
		DashScopeAudioTranscriptionOptions options = DashScopeAudioTranscriptionOptions.builder()
				.withModel("qwen-max")
				.build();
		byte[] bytes = IOUtils.readFileAsBytes("C:\\Users\\ricoyu\\output.mp3");
		ByteArrayResource resource = new ByteArrayResource(bytes) {
			@Override
			public String getFilename() {
				return "output.mp3";
			}
		};
		AudioTranscriptionPrompt prompt =
				new AudioTranscriptionPrompt(resource, options);
		AudioTranscriptionResponse response = model.call(prompt);
		String output = response.getResult().getOutput();
		System.out.println(output);
	}

}
