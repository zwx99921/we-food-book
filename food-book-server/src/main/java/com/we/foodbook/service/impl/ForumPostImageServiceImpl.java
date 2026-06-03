package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.mapper.ForumPostImageMapper;
import com.we.foodbook.mapstruct.ForumPostImageStructMapper;
import com.we.foodbook.model.po.ForumPostImage;
import com.we.foodbook.model.vo.ForumPostImageVo;
import com.we.foodbook.service.ForumPostImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛帖子图片表 服务实现类
 */

@Service
public class ForumPostImageServiceImpl extends ServiceImpl<ForumPostImageMapper, ForumPostImage> implements ForumPostImageService {

    @Autowired
    private ForumPostImageMapper forumPostImageMapper;

    @Autowired
    private ForumPostImageStructMapper forumPostImageStructMapper;

    @Override
    public List<ForumPostImageVo> getListByPostId(Integer postId) {
        LambdaQueryWrapper<ForumPostImage> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumPostImage::getPostId, postId).orderByAsc(ForumPostImage::getSortOrder);
        List<ForumPostImage> forumPostImages = forumPostImageMapper.selectList(queryWrapper);
        return forumPostImageStructMapper.entityToVoList(forumPostImages);
    }

    @Override
    public ForumPostImageVo getByPostId(Integer postId) {
        LambdaQueryWrapper<ForumPostImage> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumPostImage::getPostId, postId).orderByAsc(ForumPostImage::getSortOrder);
        return forumPostImageStructMapper.entityToVo(forumPostImageMapper.selectOne(queryWrapper));
    }

}
