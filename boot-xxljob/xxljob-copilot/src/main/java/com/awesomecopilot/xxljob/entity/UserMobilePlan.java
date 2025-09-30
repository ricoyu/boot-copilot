package com.awesomecopilot.xxljob.entity;

import com.awesomecopilot.orm.entity.BaseEntitySimple;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "t_user_mobile_plan")
public class UserMobilePlan extends BaseEntitySimple {

    @Column(name = "username")
    private String username;

    @Column(name = "nickname")
    private String nickname;

    @Column(name = "phone")
    private String phone;

    @Column(name = "info")
    private String info;

}