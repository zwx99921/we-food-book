package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.ForumLikeMapper;
import com.we.foodbook.model.po.ForumLike;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.ForumLikeService;
import com.we.foodbook.service.ForumPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */
@Service
public class ForumLikeServiceImpl extends ServiceImpl<ForumLikeMapper, ForumLike> implements ForumLikeService {

    @Autowired
    private ForumLikeMapper forumLikeMapper;

    @Autowired
    private ForumPostService forumPostService;

    @Override
    public Long countByPostId(Integer postId) {
        LambdaQueryWrapper<ForumLike> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumLike::getPostId, postId);
        return forumLikeMapper.selectCount(queryWrapper);
    }

    @Override
    public boolean isLike(Integer postId, Integer userId) {
        LambdaQueryWrapper<ForumLike> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumLike::getPostId, postId).eq(ForumLike::getUserId, userId);
        return forumLikeMapper.selectCount(queryWrapper) > 0;
    }

    @Override
    public boolean toggleLike(Integer postId, Integer userId) {
        LambdaQueryWrapper<ForumLike> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumLike::getPostId, postId).eq(ForumLike::getUserId, userId);
        ForumLike forumLike = forumLikeMapper.selectOne(queryWrapper);
        if (forumLike == null) {
            forumLike = new ForumLike();
            forumLike.setPostId(postId);
            forumLike.setUserId(userId);
            return forumLikeMapper.insert(forumLike) > 0;
        } else {
            return forumLikeMapper.deleteById(forumLike.getId()) > 0;
        }
    }

    @Override
    public PageResult<ForumPostVo> listByUserId(Integer userId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();

        Page<ForumLike> page = new Page<>(current, size);

        LambdaQueryWrapper<ForumLike> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumLike::getUserId, userId).orderByDesc(ForumLike::getCreateTime);

        Page<ForumLike> forumLikePage = forumLikeMapper.selectPage(page, queryWrapper);

        List<ForumPostVo> forumPostVoList = new ArrayList<>();
        forumLikePage.getRecords().forEach(forumLike -> {
            ForumPostVo forumPostVo = forumPostService.getByIdAndStatus(forumLike.getPostId(), 1);
            if (forumPostVo != null) {
                forumPostVoList.add(forumPostVo);
            }
        });

        PageResult<ForumPostVo> pageResult = new PageResult<>();
        pageResult.setCurrent(forumLikePage.getCurrent());
        pageResult.setSize(forumLikePage.getSize());
        pageResult.setTotal(forumLikePage.getTotal());
        pageResult.setRecords(forumPostVoList);
        return pageResult;
    }

    @Override
    public boolean removeByPostIdAndUserId(Integer postId, Integer userId) {
        LambdaQueryWrapper<ForumLike> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumLike::getPostId, postId).eq(ForumLike::getUserId, userId);
        return forumLikeMapper.delete(queryWrapper) > 0;
    }
}
