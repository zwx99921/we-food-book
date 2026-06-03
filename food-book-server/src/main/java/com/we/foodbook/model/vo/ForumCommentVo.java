package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-15
 * @description TODO
 */
@Data
public class ForumCommentVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Integer id;

    /**
     * 评论用户ID
     */
    private Integer userId;

    /**
     * 论坛帖子ID
     */
    private Integer postId;

    /**
     * 回复哪条评论（0表示顶级评论）
     */
    private Integer parentCommentId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 是否置顶
     */
    private Integer isTop;

    /**
     * 评论用户信息
     */
    private UserVo user;

    /**
     * 回复的用户信息
     */
    private UserVo replyToUser;

    /**
     * 子评论列表（懒加载时使用）
     */
    private List<ForumCommentVo> children;

    /**
     * 子评论数量
     */
    private Integer childrenCount;

}
