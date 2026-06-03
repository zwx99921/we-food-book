package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.ForumPostMapper;
import com.we.foodbook.mapper.TopicCircleMapper;
import com.we.foodbook.mapstruct.ForumPostStructMapper;
import com.we.foodbook.mapstruct.TopicCircleStructMapper;
import com.we.foodbook.mapstruct.UserStructMapper;
import com.we.foodbook.model.dto.TopicCircleDto;
import com.we.foodbook.model.po.*;
import com.we.foodbook.model.vo.*;
import com.we.foodbook.service.*;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 话题圈表 服务实现类
 */

@Service
public class TopicCircleServiceImpl extends ServiceImpl<TopicCircleMapper, TopicCircle> implements TopicCircleService {

    @Autowired
    private TopicCircleMapper topicCircleMapper;

    @Autowired
    private TopicCircleStructMapper topicCircleStructMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private TopicCirclePostService topicCirclePostService;

    @Autowired
    private TopicCircleUserService topicCircleUserService;

    @Override
    public PageResult<TopicCircleVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();
        Integer status = queryParams.getStatus();

        Page<TopicCircle> page = new Page<>(current, size);
        LambdaQueryWrapper<TopicCircle> queryWrapper = new LambdaQueryWrapper<>();

        if (status != null) {
            queryWrapper.eq(TopicCircle::getStatus, status);
        }

        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like(TopicCircle::getName, keyword);
        }

        Page<TopicCircle> topicCirclePage = topicCircleMapper.selectPage(page, queryWrapper);
        List<TopicCircleVo> topicCircleVoList = new ArrayList<>();
        topicCirclePage.getRecords().forEach(topicCircle -> {
            topicCircleVoList.add(getTopicCireCleVo(topicCircle));
        });

        PageResult<TopicCircleVo> pageResult = new PageResult<>();
        pageResult.setTotal(topicCirclePage.getTotal());
        pageResult.setCurrent(topicCirclePage.getCurrent());
        pageResult.setPages(topicCirclePage.getPages());
        pageResult.setRecords(topicCircleVoList);
        return pageResult;
    }

    @Override
    public TopicCircleVo getById(Integer topicCircleId) {
        QueryWrapper<TopicCircle> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", topicCircleId);
        TopicCircle topicCircle = topicCircleMapper.selectOne(queryWrapper);
        if (topicCircle != null) {
            return getTopicCireCleVo(topicCircle);
        }
        return null;
    }

    private TopicCircleVo getTopicCireCleVo(TopicCircle topicCircle) {
        TopicCircleVo topicCircleVo = topicCircleStructMapper.entityToVo(topicCircle);

        // 创建者信息
        topicCircleVo.setUser(userService.getById(topicCircle.getUserId()));

        // 圈子内帖子数量
        topicCircleVo.setPostCount(topicCirclePostService.countPostByCircleId(topicCircle.getId()));

        // 圈子内成员数
        topicCircleVo.setMemberCount(topicCircleUserService.countByTopicCircleId(topicCircle.getId()));

        return topicCircleVo;
    }

    @Override
    public int save(TopicCircleDto topicCircleDto) {
        TopicCircle topicCircle = topicCircleStructMapper.dtoToEntity(topicCircleDto);

        int insert = topicCircleMapper.insert(topicCircle);
        if (insert > 0) {
            // 圈子创建成功，添加圈子创建者
            TopicCircleUser topicCircleUser = new TopicCircleUser();
            topicCircleUser.setCircleId(topicCircle.getId());
            topicCircleUser.setUserId(topicCircle.getUserId());
            topicCircleUser.setCreateTime(new Date());
            topicCircleUserService.save(topicCircleUser);
        }
        return topicCircle.getId();
    }

    @Override
    public boolean update(TopicCircleDto topicCircleDto) {
        TopicCircle topicCircle = topicCircleStructMapper.dtoToEntity(topicCircleDto);
        return topicCircleMapper.updateById(topicCircle) > 0;
    }

    @Override
    public boolean remove(Integer topicCircleId) {
        return topicCircleMapper.deleteById(topicCircleId) > 0;
    }

    // 热门圈子
    @Override
    public List<TopicCircleVo> showList(int minPostCount, int minUserCount, int limit) {
        List<Map<String, Object>> maps = topicCircleMapper.hotList(minPostCount, minUserCount, limit);
        return maps.stream().map(map -> {
            TopicCircleVo vo = new TopicCircleVo();
            int userId = ((Number) map.get("user_id")).intValue();
            vo.setId(((Number) map.get("circle_id")).intValue());
            vo.setName((String) map.get("circle_name"));
            vo.setDescription((String) map.get("description"));
            vo.setPostCount(((Number) map.get("post_count")).longValue());
            vo.setMemberCount(((Number) map.get("user_count")).longValue());
            vo.setUserId(userId);
//            vo.setTotalScore(((Number) map.get("total_score")).longValue());
            vo.setCreateTime((Date) map.get("create_time"));

            UserVo user = userService.getById(userId);
            vo.setUser(user);
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public PageResult<TopicCircleVo> listByUserId(Integer userId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        Integer status = queryParams.getStatus();

        Page<TopicCircle> page = new Page<>(current, size);
        LambdaQueryWrapper<TopicCircle> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TopicCircle::getUserId, userId);

        if (status != null) {
            queryWrapper.eq(TopicCircle::getStatus, status);
        }

        Page<TopicCircle> topicCirclePage = topicCircleMapper.selectPage(page, queryWrapper);
        List<TopicCircleVo> topicCircleVoList = new ArrayList<>();
        topicCirclePage.getRecords().forEach(topicCircle -> {
            topicCircleVoList.add(getTopicCireCleVo(topicCircle));
        });
        PageResult<TopicCircleVo> pageResult = new PageResult<>();
        pageResult.setTotal(topicCirclePage.getTotal());
        pageResult.setCurrent(topicCirclePage.getCurrent());
        pageResult.setPages(topicCirclePage.getPages());
        pageResult.setRecords(topicCircleVoList);
        return pageResult;
    }
}
