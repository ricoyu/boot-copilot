package com.copilot.boot.poem.vo;

import lombok.Data;

/**
 * 诗词信息DTO
 */
@Data
public class PoetryVO {
    /**
     * 诗词ID
     */
    private Long id;
    
    /**
     * 诗词标题
     */
    private String title;
    
    /**
     * 诗词内容
     */
    private String content;
    
    /**
     * 作者
     */
    private String author;
    
    /**
     * 朝代
     */
    private String dynasty;
    
    /**
     * 注释
     */
    private String annotation;
} 