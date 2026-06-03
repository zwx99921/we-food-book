package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.TopicCircleUser;
import com.we.foodbook.model.vo.TopicCircleUserVo;
import com.we.foodbook.model.vo.UserVo;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */
public interface TopicCircleUserService extends IService<TopicCircleUser> {

    Long countByTopicCircleId(Integer topicCircleId);

    UserVo getUserByCircleIdAndUserId(Integer topicCircleId, Integer userId);

    PageResult<TopicCircleUserVo> listByCircleId(Integer circleId, QueryParams queryParams);

    boolean removeUser(Integer circleId, Integer userId);

    boolean addUser(Integer circleId, Integer userId);
}
