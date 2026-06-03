package com.we.foodbook.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-18
 * @description TODO
 */
@Data
public class FollowRelationVo implements Serializable {

    private static final long serialVersionUID = 1L;

    // 关系表ID
    private Integer id;

    // 被关注者/关注者
    private UserVo user;

    // 关注时间
    private Date createTime;

    // 是否互相关注
    private Boolean isMutualFollow;

}
