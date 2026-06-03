package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛评论表
 */

@Getter
@Setter
@TableName("forum_comment")
public class ForumComment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 评论用户ID
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 论坛帖子ID
     */
    @TableField("post_id")
    private Integer postId;

    /**
     * 回复哪条评论（0表示顶级评论）
     */
    @TableField("parent_comment_id")
    private Integer parentCommentId;

    /**
     * 评论内容
     */
    @TableField("content")
    private String content;

    /**
     * 置顶 0正常 1置顶
     */
    @TableField("is_top")
    private Integer isTop;

    /**
     * 是否删除 0正常 1删除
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
