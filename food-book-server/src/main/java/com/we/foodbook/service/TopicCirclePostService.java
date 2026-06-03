package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.TopicCirclePost;
import com.we.foodbook.model.vo.ForumPostVo;

import java.util.List;


/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 话题圈帖子关联表 服务类
 */

public interface TopicCirclePostService extends IService<TopicCirclePost> {

    PageResult<ForumPostVo> listByCircleId(Integer circleId, QueryParams queryParams);

    List<TopicCirclePost> listByPostId(Integer postId);

    List<TopicCirclePost> listByUserId(Integer userId);

    Long countPostByCircleId(Integer circleId);
}
