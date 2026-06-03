package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.ForumPostDto;
import com.we.foodbook.model.po.ForumPost;
import com.we.foodbook.model.vo.ForumPostVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛帖子表 服务类
 */

public interface ForumPostService extends IService<ForumPost> {

    PageResult<ForumPostVo> pageList(QueryParams queryParams);

    ForumPostVo getById(Integer forumPostId);

    int save(ForumPostDto forumPostDto);

    boolean update(ForumPostDto forumPostDto);

    boolean remove(Integer forumPostId);

    boolean updateStatus(Integer id, Integer status);

    ForumPostVo getByIdAndStatus(Integer forumPostId, Integer status);


    List<ForumPostVo> showList();

    PageResult<ForumPostVo> listByUserId(Integer userId,QueryParams queryParams);
}
