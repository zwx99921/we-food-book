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
 * @description 征集投稿关联表
 */

@Getter
@Setter
@TableName("collection_submission")
public class CollectionSubmission implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户ID
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 主题作品征集ID
     */
    @TableField("collection_id")
    private Integer collectionId;

    /**
     * 论坛帖子ID（投稿内容）
     */
    @TableField("post_id")
    private Integer postId;

    /**
     * 状态 1待审核 2通过 3拒绝
     */
    @TableField("status")
    private Integer status;

    /**
     * 是否删除 0否 1是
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
