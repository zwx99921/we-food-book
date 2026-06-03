package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.FollowRelation;
import com.we.foodbook.model.vo.FollowRelationVo;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */
public interface FollowRelationService extends IService<FollowRelation> {

    boolean toggleFollow(Integer followerId, Integer followingId);

    boolean isFollow(Integer followerId, Integer followingId);

    PageResult<FollowRelationVo> getFollowingList(Integer userId, QueryParams queryParams);

    PageResult<FollowRelationVo> getFollowerList(Integer userId, QueryParams queryParams);

    Long getFollowingCount(Integer userId);

    Long getFollowerCount(Integer userId);
}
