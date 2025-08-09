package com.siven.pojo;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
public class Product {
    private String productId;
    private String productName;  // 商品名称
    private String brand;  // 品牌
    private String description;  // 商品描述

    private Integer price;  // 价格
    private Integer stock;  // 库存
    private Integer status; // 状态

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
