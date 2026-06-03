package com.we.foodbook.model.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@Data
public class FollowRelationDto implements Serializable {


    private static final long serialVersionUID = 1L;

    /**
     * 关注者ID
     */
    private Integer followerId;

    /**
     * 被关注者ID
     */
    private Integer followingId;

}
