package com.we.foodbook.model.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛评论DTO
 */
@Getter
@Setter
public class ForumCommentDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 论坛帖子ID
     */
    @NotNull(message = "帖子ID不能为空")
    private Integer postId;

    /**
     * 回复哪条评论（null或0表示顶级评论）
     */
    private Integer parentCommentId;

    /**
     * 评论的用户ID
     */
    private Integer userId;

    /**
     * 评论内容
     */
    @NotBlank(message = "评论内容不能为空")
    private String content;
}
