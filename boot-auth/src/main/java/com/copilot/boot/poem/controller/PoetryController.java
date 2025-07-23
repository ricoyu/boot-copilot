package com.copilot.boot.poem.controller;

import com.awesomecopilot.common.lang.vo.Page;
import com.awesomecopilot.common.lang.vo.Result;
import com.awesomecopilot.common.lang.vo.Results;
import com.awesomecopilot.json.jackson.JacksonUtils;
import com.copilot.boot.poem.dto.CreatePoetryDTO;
import com.copilot.boot.poem.entity.Poem;
import com.copilot.boot.poem.service.PoetryService;
import com.copilot.boot.poem.vo.AppProductSpuRespVO;
import com.copilot.boot.poem.vo.PoetryVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/poetry")
@RequiredArgsConstructor
public class PoetryController {

	private final PoetryService poetryService;

	@PostMapping("/body")
	public Result httpUtilsPostBody(@RequestBody Map<String, Object> body) {
		System.out.print(JacksonUtils.toPrettyJson(body));
		return Results.success().build();
	}

	@PostMapping
	public Result createPoetry(@Valid @RequestBody CreatePoetryDTO request) {
		Poem poetry = poetryService.createPoetry(request);
		return Results.success().data(poetry).build();
	}

	/**
	 * 分页查询诗人的所有作品
	 *
	 * @param author 诗人姓名
	 * @return 诗词列表
	 */
	@PostMapping("/author")
	public Result getPoetryByAuthor(
			@RequestParam String author,
			@RequestParam(required = false) String content,
			@RequestBody Page page) {
		List<PoetryVO> results = poetryService.findByAuthor(author, content, page);
		AppProductSpuRespVO respVO = new AppProductSpuRespVO();
		respVO.setPicUrl("https://demo26.crmeb.net/uploads/attach/2021/11/20211113/big_3bb9729b7b748b2f297df7bacac2f236.png");
		respVO.setSliderPicUrls(List.of("https://static.iocoder.cn/mall/a79f5d2ea6bf0c3c11b2127332dfe2df.jpg","https://static.iocoder.cn/mall/7f46e98ece1920e1a4082dfc72bcd72a.jpg","https://static.iocoder.cn/mall/bfb275263d02ab081b8670a752f2823f.jpg","https://static.iocoder.cn/mall/e499a4dc489cda7b8d472cb3a3b348b7.jpg","https://static.iocoder.cn/mall/06fa150a47163e973bb4806a380afaab.jpg"));
		respVO.setBirthday(LocalDateTime.now() );
		//String prettyJson = JacksonUtils.toPrettyJson(respVO);
		//System.out.println(prettyJson);
		return Results.success()
				.page(page)
				.data(respVO)
				.build();
	}
} 