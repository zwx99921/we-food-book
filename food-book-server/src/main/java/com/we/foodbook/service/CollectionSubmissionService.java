package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.CollectionSubmission;
import com.we.foodbook.model.vo.CollectionSubmissionVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 征集投稿关联表 服务类
 */

public interface CollectionSubmissionService extends IService<CollectionSubmission> {

    PageResult<CollectionSubmissionVo> pageListByCollectionId(QueryParams queryParams, Integer collectionId);

    List<CollectionSubmission> getListByCollectionId(Integer collectionId);

    List<CollectionSubmission> getListByUserIdAndPostId(Integer userId, Integer postId);

    boolean audit(Integer id, Integer status);
}
