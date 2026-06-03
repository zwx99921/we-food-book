package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.ForumCollectMapper;
import com.we.foodbook.model.po.ForumCollect;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.ForumCollectService;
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
public class ForumCollectServiceImpl extends ServiceImpl<ForumCollectMapper, ForumCollect> implements ForumCollectService {

    @Autowired
    private ForumCollectMapper forumCollectMapper;

    @Autowired
    private ForumPostService forumPostService;

    @Override
    public Long countByPostId(Integer postId) {
        LambdaQueryWrapper<ForumCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumCollect::getPostId, postId);
        return forumCollectMapper.selectCount(queryWrapper);
    }

    @Override
    public boolean isCollect(Integer postId, Integer userId) {
        LambdaQueryWrapper<ForumCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumCollect::getPostId, postId).eq(ForumCollect::getUserId, userId);
        return forumCollectMapper.selectCount(queryWrapper) > 0;
    }

    @Override
    public boolean toggleCollect(Integer postId, Integer userId) {
        LambdaQueryWrapper<ForumCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumCollect::getPostId, postId).eq(ForumCollect::getUserId, userId);
        ForumCollect forumCollect = forumCollectMapper.selectOne(queryWrapper);
        if (forumCollect == null) {
            forumCollect = new ForumCollect();
            forumCollect.setPostId(postId);
            forumCollect.setUserId(userId);
            return forumCollectMapper.insert(forumCollect) > 0;
        }else {
            return forumCollectMapper.deleteById(forumCollect.getId()) > 0;
        }
    }

    @Override
    public PageResult<ForumPostVo> listByUserId(Integer userId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        LambdaQueryWrapper<ForumCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumCollect::getUserId, userId)
                .orderByDesc(ForumCollect::getCreateTime);

        Page<ForumCollect> page = new Page<>(current, size);
        Page<ForumCollect> forumCollectPage = forumCollectMapper.selectPage(page, queryWrapper);

        List<ForumPostVo> forumPostVoList = new ArrayList<>();
        forumCollectPage.getRecords().forEach(forumCollect -> {
            ForumPostVo forumPostVo = forumPostService.getByIdAndStatus(forumCollect.getPostId(),1);

            if (forumPostVo != null) {
                forumPostVoList.add(forumPostVo);
            }
        });

        PageResult<ForumPostVo> pageResult = new PageResult<>();
        pageResult.setCurrent(forumCollectPage.getCurrent());
        pageResult.setSize(forumCollectPage.getSize());
        pageResult.setTotal(forumCollectPage.getTotal());
        pageResult.setRecords(forumPostVoList);
        return pageResult;
    }

    @Override
    public boolean removeByPostIdAndUserId(Integer postId, Integer userId) {
        LambdaQueryWrapper<ForumCollect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumCollect::getPostId, postId).eq(ForumCollect::getUserId, userId);
        return forumCollectMapper.delete(queryWrapper) > 0;
    }
}
