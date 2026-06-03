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
 * @description 主题作品征集表
 */

@Getter
@Setter
@TableName("theme_collection")
public class ThemeCollection implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * 征集内容
     */
    @TableField("content")
    private String content;

    /**
     * 状态 1进行中 0已结束
     */
    @TableField("status")
    private Integer status;

    /**
     * 删除标志 0正常 1禁用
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
