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
 * @description 话题圈表
 */

@Getter
@Setter
@TableName("topic_circle")
public class TopicCircle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 发起用户ID
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 话题圈名称
     */
    @TableField("name")
    private String name;

    /**
     * 话题圈介绍
     */
    @TableField("description")
    private String description;

    /**
     * 状态 1正常 0关闭
     */
    @TableField("status")
    private Integer status;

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
