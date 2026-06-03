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
 * @description 帖子类型关联表
 */

@Getter
@Setter
@TableName("forum_post_type_rel")
public class ForumPostTypeRel implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 帖子ID
     */
    @TableField("post_id")
    private Integer postId;

    /**
     * 类型ID
     */
    @TableField("type_id")
    private Integer typeId;

    /**
     * 是否删除 0正常 1删除
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
}
