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
 * @description 话题圈帖子关联表
 */

@Getter
@Setter
@TableName("topic_circle_post")
public class TopicCirclePost implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 参与用户ID
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 话题圈ID
     */
    @TableField("circle_id")
    private Integer circleId;

    /**
     * 论坛帖子ID
     */
    @TableField("post_id")
    private Integer postId;

    /**
     * 是否删除 1 是 0 否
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
