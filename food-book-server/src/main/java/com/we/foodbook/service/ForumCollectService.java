package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.ForumCollect;
import com.we.foodbook.model.vo.ForumPostVo;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */
public interface ForumCollectService extends IService<ForumCollect> {

    Long countByPostId(Integer postId);

    boolean isCollect(Integer postId, Integer userId);

    boolean toggleCollect(Integer postId, Integer userId);

    PageResult<ForumPostVo> listByUserId(Integer userId, QueryParams queryParams);

    boolean removeByPostIdAndUserId(Integer postId, Integer userId);
}
