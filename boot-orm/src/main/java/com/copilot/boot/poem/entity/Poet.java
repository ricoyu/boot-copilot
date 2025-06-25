package com.copilot.boot.poem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "poet")
public class Poet extends BaseEntity {

    /**
     * 诗人姓名
     */
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * 所属朝代
     */
    @Column(nullable = false, length = 20)
    private String dynasty;

    /**
     * 出生年份
     */
    @Column(name = "birth_year")
    private Integer birthYear;

    /**
     * 逝世年份
     */
    @Column(name = "death_year")
    private Integer deathYear;

    /**
     * 诗人简介
     */
    @Column(columnDefinition = "TEXT")
    private String description;
}