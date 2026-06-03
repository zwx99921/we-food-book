package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.CollectionSubmissionMapper;
import com.we.foodbook.mapstruct.CollectionSubmissionStructMapper;
import com.we.foodbook.model.po.CollectionSubmission;
import com.we.foodbook.model.vo.CollectionSubmissionVo;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.CollectionSubmissionService;
import com.we.foodbook.service.ForumPostService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 征集投稿关联表 服务实现类
 */

@Slf4j
@Service
public class CollectionSubmissionServiceImpl extends ServiceImpl<CollectionSubmissionMapper, CollectionSubmission> implements CollectionSubmissionService {

    @Autowired
    private CollectionSubmissionMapper collectionSubmissionMapper;

    @Autowired
    private CollectionSubmissionStructMapper collectionSubmissionStructMapper;

    @Autowired
    private ForumPostService forumPostService;

    @Override
    public List<CollectionSubmission> getListByCollectionId(Integer collectionId) {
        LambdaQueryWrapper<CollectionSubmission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CollectionSubmission::getCollectionId, collectionId);
        return collectionSubmissionMapper.selectList(queryWrapper);
    }

    /**
     * 根据用户ID和帖子ID获取征集投稿信息
     */
    @Override
    public List<CollectionSubmission> getListByUserIdAndPostId(Integer userId, Integer postId) {
        LambdaQueryWrapper<CollectionSubmission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CollectionSubmission::getUserId, userId)
                .eq(CollectionSubmission::getPostId, postId);
        return collectionSubmissionMapper.selectList(queryWrapper);
    }

    @Override
    public PageResult<CollectionSubmissionVo> pageListByCollectionId(QueryParams queryParams, Integer collectionId) {

        Integer current = queryParams.getCurrent();
        Integer size = queryParams.getSize();
        Page<CollectionSubmission> page = new Page<>(current, size);

        LambdaQueryWrapper<CollectionSubmission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CollectionSubmission::getCollectionId, collectionId);
        Page<CollectionSubmission> collectionSubmissionPage = collectionSubmissionMapper.selectPage(page, queryWrapper);

        List<CollectionSubmissionVo> collectionSubmissionVoList = new ArrayList<>();
        collectionSubmissionPage.getRecords().forEach(collectionSubmission -> {
            CollectionSubmissionVo collectionSubmissionVo = getCollectionSubmissionVo(collectionSubmission);
            collectionSubmissionVoList.add(collectionSubmissionVo);
        });

        PageResult<CollectionSubmissionVo> pageResult = new PageResult<>();
        pageResult.setTotal(collectionSubmissionPage.getTotal());
        pageResult.setCurrent(collectionSubmissionPage.getCurrent());
        pageResult.setSize(collectionSubmissionPage.getSize());
        pageResult.setPages(collectionSubmissionPage.getPages());
        pageResult.setRecords(collectionSubmissionVoList);

        return pageResult;
    }

    private CollectionSubmissionVo getCollectionSubmissionVo(CollectionSubmission collectionSubmission) {
        CollectionSubmissionVo collectionSubmissionVo = collectionSubmissionStructMapper.entityToVo(collectionSubmission);
        ForumPostVo forumPostVo = forumPostService.getById(collectionSubmission.getPostId());
        collectionSubmissionVo.setForumPost(forumPostVo);
        return collectionSubmissionVo;
    }

    /**
     * 审核
     */
    @Override
    public boolean audit(Integer id, Integer status) {

        if (id == null || status == null) {
            log.warn("审核参数不能为空");
            return false;
        }

        if (status != 2 && status != 3) {
            log.warn("审核状态不合法: {}", status);
            return false;
        }

        CollectionSubmission collectionSubmission = collectionSubmissionMapper.selectById(id);
        if (collectionSubmission == null) {
            log.warn("投稿记录不存在: id={}", id);
            return false;
        }

        if (collectionSubmission.getStatus() != 1) {
            log.warn("该投稿已审核过，无法重复审核: id={}, currentStatus={}", id, collectionSubmission.getStatus());
            return false;
        }

        collectionSubmission.setStatus(status);

        return collectionSubmissionMapper.updateById(collectionSubmission) > 0;
    }
}
