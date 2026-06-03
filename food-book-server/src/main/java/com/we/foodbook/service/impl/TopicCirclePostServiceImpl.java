package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.po.TopicCirclePost;
import com.we.foodbook.mapper.TopicCirclePostMapper;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.ForumPostService;
import com.we.foodbook.service.TopicCirclePostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 话题圈帖子关联表 服务实现类
 */

@Service
public class TopicCirclePostServiceImpl extends ServiceImpl<TopicCirclePostMapper, TopicCirclePost> implements TopicCirclePostService {

    @Autowired
    private TopicCirclePostMapper topicCirclePostMapper;

    @Autowired
    private ForumPostService forumPostService;

    // 根据圈子ID 获取帖子列表
    @Override
    public PageResult<ForumPostVo> listByCircleId(Integer circleId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        Page<TopicCirclePost> page = new Page<>(current,size);
        LambdaQueryWrapper<TopicCirclePost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCirclePost::getCircleId, circleId);
        Page<TopicCirclePost> topicCirclePostPage = topicCirclePostMapper.selectPage(page, queryWrapper);
        List<TopicCirclePost> topicCirclePostList = topicCirclePostPage.getRecords();
        List<ForumPostVo> forumPostVoList = getForumPostVoList(topicCirclePostList);
        PageResult<ForumPostVo> pageResult = new PageResult<>();
        pageResult.setTotal(topicCirclePostPage.getTotal());
        pageResult.setCurrent(topicCirclePostPage.getCurrent());
        pageResult.setPages(topicCirclePostPage.getPages());
        pageResult.setRecords(forumPostVoList);
        return pageResult;
    }

    private List<ForumPostVo> getForumPostVoList(List<TopicCirclePost> topicCirclePostList) {
        List<ForumPostVo> forumPostVoList = new ArrayList<>();
        topicCirclePostList.forEach(topicCirclePost -> {
            ForumPostVo forumPostVo = forumPostService.getById(topicCirclePost.getPostId());
            forumPostVoList.add(forumPostVo);
        });
        return forumPostVoList;
    }

    @Override
    public List<TopicCirclePost> listByPostId(Integer postId) {
        LambdaQueryWrapper<TopicCirclePost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCirclePost::getPostId, postId);
        return topicCirclePostMapper.selectList(queryWrapper);
    }

    @Override
    public List<TopicCirclePost> listByUserId(Integer userId) {
        LambdaQueryWrapper<TopicCirclePost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCirclePost::getUserId, userId);
        return topicCirclePostMapper.selectList(queryWrapper);
    }

    @Override
    public Long countPostByCircleId(Integer circleId) {
        LambdaQueryWrapper<TopicCirclePost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCirclePost::getCircleId, circleId);
        return topicCirclePostMapper.selectCount(queryWrapper);
    }


}
