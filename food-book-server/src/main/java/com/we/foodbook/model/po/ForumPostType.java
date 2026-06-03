package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 帖子类型字典表
 */

@Getter
@Setter
@TableName("forum_post_type")
public class ForumPostType implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 类型代码 home/restaurant/takeout
     */
    @TableField("type_code")
    private String typeCode;

    /**
     * 类型名称 自制/餐厅/外卖
     */
    @TableField("type_name")
    private String typeName;

    /**
     * 排序
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 删除标志 0正常 1禁用
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;
}
