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
 * @description 论坛帖子表
 */

@Getter
@Setter
@TableName("forum_post")
public class ForumPost implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 发布用户ID
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 帖子标题
     */
    @TableField("title")
    private String title;

    /**
     * 论坛内容
     */
    @TableField("content")
    private String content;

    /**
     * 状态 1正常 0删除
     */
    @TableField("status")
    private Integer status;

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
