package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.FollowRelationMapper;
import com.we.foodbook.model.po.FollowRelation;
import com.we.foodbook.model.vo.FollowRelationVo;
import com.we.foodbook.model.vo.UserVo;
import com.we.foodbook.service.FollowRelationService;
import com.we.foodbook.service.UserService;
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
public class FollowRelationServiceImpl extends ServiceImpl<FollowRelationMapper, FollowRelation> implements FollowRelationService {

    @Autowired
    private FollowRelationMapper followRelationMapper;

    @Autowired
    private UserService userService;

    @Override
    public boolean toggleFollow(Integer followerId, Integer followingId) {
        LambdaQueryWrapper<FollowRelation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowRelation::getFollowerId, followerId)
                .eq(FollowRelation::getFollowingId, followingId);

        FollowRelation followRelation = followRelationMapper.selectOne(queryWrapper);
        if (followRelation != null) {   // 已关注
            return followRelationMapper.deleteById(followRelation.getId()) > 0; // 取消关注
        } else { // 未关注
            followRelation = new FollowRelation();
            followRelation.setFollowerId(followerId);
            followRelation.setFollowingId(followingId);
            return followRelationMapper.insert(followRelation) > 0; // 关注
        }
    }

    @Override
    public boolean isFollow(Integer followerId, Integer followingId) {
        LambdaQueryWrapper<FollowRelation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowRelation::getFollowerId, followerId)
                .eq(FollowRelation::getFollowingId, followingId);
        return followRelationMapper.selectCount(queryWrapper) > 0;
    }

    @Override
    public PageResult<FollowRelationVo> getFollowingList(Integer userId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        Page<FollowRelation> page = new Page<>(current, size);

        LambdaQueryWrapper<FollowRelation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowRelation::getFollowerId, userId).orderByDesc(FollowRelation::getCreateTime);

        Page<FollowRelation> followRelationPage = followRelationMapper.selectPage(page, queryWrapper);

        List<FollowRelationVo> followRelationVoList = new ArrayList<>();

        followRelationPage.getRecords().forEach(followRelation -> {
            FollowRelationVo followRelationVo = new FollowRelationVo();

            UserVo userVo = userService.getById(followRelation.getFollowingId());

            followRelationVo.setId(followRelation.getId());
            followRelationVo.setUser(userVo);
            followRelationVo.setCreateTime(followRelation.getCreateTime());

            // 是否互相关注
            followRelationVo.setIsMutualFollow(isFollow(followRelation.getFollowingId(), followRelation.getFollowerId()));

            followRelationVoList.add(followRelationVo);
        });

        PageResult<FollowRelationVo> pageResult = new PageResult<>();
        pageResult.setCurrent(followRelationPage.getCurrent());
        pageResult.setPages(followRelationPage.getPages());
        pageResult.setSize(followRelationPage.getSize());
        pageResult.setTotal(followRelationPage.getTotal());
        pageResult.setRecords(followRelationVoList);
        return pageResult;
    }

    @Override
    public PageResult<FollowRelationVo> getFollowerList(Integer userId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        Page<FollowRelation> page = new Page<>(current, size);
        LambdaQueryWrapper<FollowRelation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowRelation::getFollowingId, userId).orderByDesc(FollowRelation::getCreateTime);
        Page<FollowRelation> followRelationPage = followRelationMapper.selectPage(page, queryWrapper);
        List<FollowRelationVo> followRelationVoList = new ArrayList<>();
        followRelationPage.getRecords().forEach(followRelation -> {
            FollowRelationVo followRelationVo = new FollowRelationVo();
            UserVo userVo = userService.getById(followRelation.getFollowerId());
            followRelationVo.setId(followRelation.getId());
            followRelationVo.setUser(userVo);
            followRelationVo.setCreateTime(followRelation.getCreateTime());
            // 是否互相关注
            followRelationVo.setIsMutualFollow(isFollow(followRelation.getFollowerId(), followRelation.getFollowingId()));
            followRelationVoList.add(followRelationVo);
        });
        PageResult<FollowRelationVo> pageResult = new PageResult<>();
        pageResult.setCurrent(followRelationPage.getCurrent());
        pageResult.setPages(followRelationPage.getPages());
        pageResult.setSize(followRelationPage.getSize());
        pageResult.setTotal(followRelationPage.getTotal());
        pageResult.setRecords(followRelationVoList);
        return pageResult;
    }

    @Override
    public Long getFollowingCount(Integer userId) {
        LambdaQueryWrapper<FollowRelation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowRelation::getFollowerId, userId);
        return followRelationMapper.selectCount(queryWrapper);
    }

    @Override
    public Long getFollowerCount(Integer userId) {
        LambdaQueryWrapper<FollowRelation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowRelation::getFollowingId, userId);
        return followRelationMapper.selectCount(queryWrapper);
    }
}
