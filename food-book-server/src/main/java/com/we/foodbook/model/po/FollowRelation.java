package com.we.foodbook.model.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@TableName("follow_relation")
@Getter
@Setter
public class FollowRelation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 关注关系ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 关注者ID
     */
    @TableField("follower_id")
    private Integer followerId;

    /**
     * 被关注者ID
     */
    @TableField("following_id")
    private Integer followingId;


    /**
     * 是否删除 0正常 1禁用
     */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;


    /**
     * 关注时间
     */
    @TableField("create_time")
    private Date createTime;

}
