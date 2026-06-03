package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.ForumLike;
import com.we.foodbook.model.vo.ForumPostVo;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */
public interface ForumLikeService extends IService<ForumLike> {


    Long countByPostId(Integer postId);

    boolean isLike(Integer postId, Integer userId);

    boolean toggleLike(Integer postId, Integer userId);

    PageResult<ForumPostVo> listByUserId(Integer userId, QueryParams queryParams);

    boolean removeByPostIdAndUserId(Integer postId, Integer userId);
}
