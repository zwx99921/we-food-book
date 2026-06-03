package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.mapper.ForumPostTypeMapper;
import com.we.foodbook.mapstruct.ForumPostTypeStructMapper;
import com.we.foodbook.model.po.ForumPostType;
import com.we.foodbook.model.vo.ForumPostTypeVo;
import com.we.foodbook.service.ForumPostTypeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 帖子类型字典表 服务实现类
 */

@Slf4j
@Service
public class ForumPostTypeServiceImpl extends ServiceImpl<ForumPostTypeMapper, ForumPostType> implements ForumPostTypeService {

    @Autowired
    private ForumPostTypeMapper forumPostTypeMapper;

    @Autowired
    private ForumPostTypeStructMapper forumPostTypeStructMapper;

    @Override
    public ForumPostTypeVo getById(Integer id) {
        ForumPostType forumPostType = forumPostTypeMapper.selectById(id);
        if (forumPostType != null) {
            return forumPostTypeStructMapper.entityToVo(forumPostType);
        }
        return null;
    }
}
