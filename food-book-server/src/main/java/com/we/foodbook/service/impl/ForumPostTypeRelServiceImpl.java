package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.mapper.ForumPostTypeRelMapper;
import com.we.foodbook.model.po.ForumPostTypeRel;
import com.we.foodbook.service.ForumPostTypeRelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 帖子类型关联表 服务实现类
 */

@Slf4j
@Service
public class ForumPostTypeRelServiceImpl extends ServiceImpl<ForumPostTypeRelMapper, ForumPostTypeRel> implements ForumPostTypeRelService {

    @Autowired
    private ForumPostTypeRelMapper forumPostTypeRelMapper;

    @Override
    public List<ForumPostTypeRel> getByPostId(Integer postId) {
        QueryWrapper<ForumPostTypeRel> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("post_id", postId);
        return forumPostTypeRelMapper.selectList(queryWrapper);
    }

    @Override
    public List<ForumPostTypeRel> getByTypeId(Integer typeId) {
        QueryWrapper<ForumPostTypeRel> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type_id", typeId);
        return forumPostTypeRelMapper.selectList(queryWrapper);
    }


}
