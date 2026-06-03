package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.TopicCircleMapper;
import com.we.foodbook.mapper.TopicCircleUserMapper;
import com.we.foodbook.model.po.TopicCircle;
import com.we.foodbook.model.po.TopicCircleUser;
import com.we.foodbook.model.vo.TopicCircleUserVo;
import com.we.foodbook.model.vo.UserVo;
import com.we.foodbook.service.TopicCircleUserService;
import com.we.foodbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Service
public class TopicCircleUserServiceImpl extends ServiceImpl<TopicCircleUserMapper, TopicCircleUser> implements TopicCircleUserService {

    @Autowired
    private TopicCircleUserMapper topicCircleUserMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private TopicCircleMapper topicCircleMapper;

    @Override
    public Long countByTopicCircleId(Integer topicCircleId) {
        LambdaQueryWrapper<TopicCircleUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCircleUser::getCircleId, topicCircleId);
        return topicCircleUserMapper.selectCount(queryWrapper);
    }

    @Override
    public UserVo getUserByCircleIdAndUserId(Integer topicCircleId, Integer userId) {
        LambdaQueryWrapper<TopicCircleUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCircleUser::getCircleId, topicCircleId);
        queryWrapper.eq(TopicCircleUser::getUserId, userId);
        TopicCircleUser topicCircleUser = topicCircleUserMapper.selectOne(queryWrapper);
        if (topicCircleUser != null) {
            return userService.getById(topicCircleUser.getUserId());
        }
        return null;
    }

    @Override
    public PageResult<TopicCircleUserVo> listByCircleId(Integer circleId, QueryParams queryParams) {

        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        List<TopicCircleUserVo> topicCircleUserVoList = new ArrayList<>();

        TopicCircle topicCircle = topicCircleMapper.selectById(circleId);
        if (current == 1) {
            QueryWrapper<TopicCircleUser> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("circle_id", circleId);
            queryWrapper.eq("user_id", topicCircle.getUserId());
            TopicCircleUser topicCircleUser = topicCircleUserMapper.selectOne(queryWrapper);
            TopicCircleUserVo topicCircleUserVo = new TopicCircleUserVo();
            if (topicCircleUser != null) {
                topicCircleUserVo.setId(topicCircleUser.getId());
                topicCircleUserVo.setUser(userService.getById(topicCircleUser.getUserId()));
                topicCircleUserVo.setCreateTime(topicCircleUser.getCreateTime());
            } else {
                topicCircleUserVo.setUser(userService.getById(topicCircle.getUserId()));
                topicCircleUserVo.setCreateTime(topicCircle.getCreateTime());
            }
            topicCircleUserVo.setIsCreator(true);
            topicCircleUserVoList.add(topicCircleUserVo);
        }


        LambdaQueryWrapper<TopicCircleUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCircleUser::getCircleId, circleId);
        Page<TopicCircleUser> page = new Page<>(current,size);
        Page<TopicCircleUser> topicCircleUserPage = topicCircleUserMapper.selectPage(page, queryWrapper);

        topicCircleUserPage.getRecords().forEach(topicCircleUser -> {
            if (topicCircleUser.getUserId().equals(topicCircle.getUserId())){
               return;
            }
            TopicCircleUserVo topicCircleUserVo = new TopicCircleUserVo();
            topicCircleUserVo.setId(topicCircleUser.getId());
            topicCircleUserVo.setUser(userService.getById(topicCircleUser.getUserId()));
            topicCircleUserVo.setCreateTime(topicCircleUser.getCreateTime());
            topicCircleUserVoList.add(topicCircleUserVo);
        });

        PageResult<TopicCircleUserVo> pageResult = new PageResult<>();
        pageResult.setTotal(topicCircleUserPage.getTotal());
        pageResult.setCurrent(topicCircleUserPage.getCurrent());
        pageResult.setSize(topicCircleUserPage.getSize());
        pageResult.setPages(topicCircleUserPage.getPages());
        pageResult.setRecords(topicCircleUserVoList);
        return pageResult;
    }

    @Override
    public boolean removeUser(Integer circleId, Integer userId) {
        LambdaQueryWrapper<TopicCircleUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCircleUser::getCircleId, circleId);
        queryWrapper.eq(TopicCircleUser::getUserId, userId);
        return topicCircleUserMapper.delete(queryWrapper) > 0;
    }

    @Override
    public boolean addUser(Integer circleId, Integer userId) {
        LambdaQueryWrapper<TopicCircleUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCircleUser::getCircleId, circleId);
        queryWrapper.eq(TopicCircleUser::getUserId, userId);
        if (topicCircleUserMapper.selectCount(queryWrapper) == 0) {
            TopicCircleUser topicCircleUser = new TopicCircleUser();
            topicCircleUser.setCircleId(circleId);
            topicCircleUser.setUserId(userId);
            return topicCircleUserMapper.insert(topicCircleUser) > 0;
        }
        return false;
    }
}
