package com.copilot.boot.poem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "poem")
public class Poem extends BaseEntity {

    /**
     * 诗词标题
     */
    @Column(nullable = false, length = 100)
    private String title;

    /**
     * 诗词内容
     */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    /**
     * 作者
     */
    @Column(name = "author", nullable = false)
    private String author;

    /**
     * 朝代
     */
    @Column(nullable = false, length = 20)
    private String dynasty;

    /**
     * 注释（对诗词内容的解释说明）
     */
    @Column(columnDefinition = "TEXT")
    private String annotation;
}