package com.copilot.boot.poem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePoetryDTO {

    private Long id;
    
    @NotBlank(message = "诗词标题不能为空")
    private String title;
    
    @NotBlank(message = "诗词内容不能为空")
    private String content;
    
    @NotNull(message = "诗人不能为空")
    private String author;
    
    @NotBlank(message = "朝代不能为空")
    private String dynasty;

} 