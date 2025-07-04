package com.awesomecopilot.sharding.entity;

import com.awesomecopilot.orm.entity.BaseEntityShowflake;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * 支付订单
 * <p/>
 * Copyright: Copyright (c) 2025-06-26 21:36
 * <p/>
 * Company: Sexy Uncle Inc.
 * <p/>

 * @author Rico Yu  ricoyu520@gmail.com
 * @version 1.0
 */
@Data
@Entity
@Table(name = "pay_order")
public class PayOrder extends BaseEntityShowflake {

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "`count`")  // 使用反引号包裹字段名，因为count是SQL关键字
    private Integer count;
}