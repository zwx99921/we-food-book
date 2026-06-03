package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 轮播图表
 */

@Getter
@Setter
@TableName("carousel")
public class Carousel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 轮播图标题
     */
    @TableField("title")
    private String title;

    /**
     * 轮播图描述
     */
    @TableField("description")
    private String description;

    /**
     * 轮播图地址
     */
    @TableField("image_url")
    private String imageUrl;

    /**
     * 轮播图链接地址
     */
    @TableField("link_url")
    private String linkUrl;

    /**
     * 排序（数字越小越靠前）
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 状态 1正常 0禁用
     */
    @TableField("status")
    private Integer status;

    /**
     * 是否删除 1正常 0删除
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
