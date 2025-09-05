package com.copilot.boot.rocketmq.entity;

import com.awesomecopilot.orm.converter.StringListConverter;
import com.awesomecopilot.orm.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "sys_role")
public class SysRole extends BaseEntity {
    
    @Column(name = "role_code", nullable = false, length = 20)
    private String roleCode;
    
    @Column(name = "role_description", length = 50)
    private String roleDescription;

    @Convert(converter = StringListConverter.class)
    @Column(name = "permissions", nullable = false, length = 50)
    private List<String> permissions;
    
    @Column(name = "creater", length = 50)
    private String creater;

    @Column(name = "updater", length = 50)
    private String updater;
}