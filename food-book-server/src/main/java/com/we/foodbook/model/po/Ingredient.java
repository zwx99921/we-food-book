package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 食材表
 */

@Getter
@Setter
@TableName("ingredient")
public class Ingredient implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 食材名称
     */
    @TableField("name")
    private String name;

    /**
     * 食材图片地址
     */
    @TableField("image_url")
    private String imageUrl;

    /**
     * 食材介绍
     */
    @TableField("introduction")
    private String introduction;

    /**
     * 热量（千卡/100g）
     */
    @TableField("calories")
    private Integer calories;

    /**
     * 蛋白质(g/100g)
     */
    @TableField("protein")
    private BigDecimal protein;

    /**
     * 脂肪(g/100g)
     */
    @TableField("fat")
    private BigDecimal fat;

    /**
     * 碳水化合物(g/100g)
     */
    @TableField("carb")
    private BigDecimal carb;

    /**
     * 逻辑删除 0正常 1删除
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
}
