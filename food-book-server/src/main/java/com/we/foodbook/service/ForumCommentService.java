package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.ForumCommentDto;
import com.we.foodbook.model.po.ForumComment;
import com.we.foodbook.model.vo.ForumCommentVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛评论表 服务类
 */

public interface ForumCommentService extends IService<ForumComment> {

    Long getTotalCommentCount(Integer postId);

    PageResult<ForumCommentVo> pageListByPostId(QueryParams queryParams, Integer postId);

    PageResult<ForumCommentVo> getAllChildrenByParentId(Integer parentCommentId,QueryParams queryParams);

    boolean addComment(ForumCommentDto commentDto);

    boolean toggleTop(Integer commentId);
}

