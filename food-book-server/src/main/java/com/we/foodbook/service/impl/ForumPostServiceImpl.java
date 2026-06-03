package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.config.FileUploadConfig;
import com.we.foodbook.mapper.*;
import com.we.foodbook.mapstruct.ForumPostStructMapper;
import com.we.foodbook.model.dto.ForumPostDto;
import com.we.foodbook.model.po.*;
import com.we.foodbook.model.vo.ForumPostImageVo;
import com.we.foodbook.model.vo.ForumPostTypeVo;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.*;
import com.we.foodbook.utils.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛帖子表 服务实现类
 */

@Slf4j
@Service
public class ForumPostServiceImpl extends ServiceImpl<ForumPostMapper, ForumPost> implements ForumPostService {

    @Autowired
    private ForumPostMapper forumPostMapper;

    @Autowired
    private ForumPostStructMapper forumPostStructMapper;

    @Autowired
    private ForumPostImageService forumPostImageService;

    @Autowired
    private ForumPostTypeRelService forumPostTypeRelService;

    @Autowired
    private ForumPostTypeService forumPostTypeService;

    @Autowired
    private UserService userService;

    @Autowired
    private FileUploadConfig fileUploadConfig;

    @Autowired
    private ForumPostImageMapper forumPostImageMapper;

    @Autowired
    private ForumPostTypeRelMapper forumPostTypeRelMapper;

    @Autowired
    private TopicCirclePostMapper topicCirclePostMapper;

    @Autowired
    private CollectionSubmissionMapper collectionSubmissionMapper;

    @Autowired
    private ForumLikeMapper forumLikeMapper;

    @Autowired
    private ForumCollectMapper forumCollectMapper;

    @Autowired
    private BrowseHistoryMapper browseHistoryMapper;

    /**
     * 获取帖子列表
     */
    @Override
    public PageResult<ForumPostVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();
        Integer status = queryParams.getStatus();

        Page<ForumPost> page = new Page<>(current,size);
        LambdaQueryWrapper<ForumPost> queryWrapper = new LambdaQueryWrapper<>();

        if (status != null) {
            queryWrapper.eq(ForumPost::getStatus,status);
        }

        queryWrapper.like(ForumPost::getTitle,keyword).orderByDesc(ForumPost::getCreateTime);

        Page<ForumPost> forumPostPage = forumPostMapper.selectPage(page,queryWrapper);

        // 数据转换
        List<ForumPostVo> forumPostVoList = new ArrayList<>();
        forumPostPage.getRecords().forEach(forumPost -> {
            forumPostVoList.add(getForumPostVo(forumPost));
        });

        return new PageResult<>(forumPostPage.getTotal(),forumPostPage.getCurrent(),forumPostPage.getSize(),forumPostPage.getPages(),forumPostVoList);
    }

    /**
     * 根据ID获取帖子信息
     */
    @Override
    public ForumPostVo getById(Integer forumPostId) {
        QueryWrapper<ForumPost> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", forumPostId);
        ForumPost forumPost = forumPostMapper.selectOne(queryWrapper);

        if (forumPost != null) {
            return getForumPostVo(forumPost);
        }
        return null;
    }

    @Override
    public int save(ForumPostDto forumPostDto) {
        ForumPost forumPost = forumPostStructMapper.dtoToEntity(forumPostDto);
        forumPost.setStatus(1);
        forumPostMapper.insert(forumPost);

        Integer postId = forumPost.getId();

        //  图片
        if (forumPostDto.getImages() != null && !forumPostDto.getImages().isEmpty()) {
            int sortOrder = 0;
            for (MultipartFile image : forumPostDto.getImages()) {
                String imageUrl = FileUtils.uploadFile(image, fileUploadConfig.getArticle());
                ForumPostImage forumPostImage = new ForumPostImage();
                forumPostImage.setPostId(postId);
                forumPostImage.setImageUrl(imageUrl);
                forumPostImage.setSortOrder(sortOrder++);
                forumPostImageMapper.insert(forumPostImage);
            }
        }

        //  类型
        if (forumPostDto.getTypeIds() != null && !forumPostDto.getTypeIds().isEmpty()) {
            for (Integer typeId : forumPostDto.getTypeIds()) {
                ForumPostTypeRel typeRel = new ForumPostTypeRel();
                typeRel.setPostId(postId);
                typeRel.setTypeId(typeId);
                forumPostTypeRelMapper.insert(typeRel);
            }
        }

        //  圈子
        if (forumPostDto.getTopicCircleId() != null && forumPostDto.getTopicCircleId() > 0) {
            TopicCirclePost topicCirclePost = new TopicCirclePost();
            topicCirclePost.setPostId(postId);
            topicCirclePost.setUserId(forumPostDto.getUserId());
            topicCirclePost.setCircleId(forumPostDto.getTopicCircleId());
            topicCirclePostMapper.insert(topicCirclePost);
        }

        //  作品征集
        if (forumPostDto.getThemeCollectionId() != null && forumPostDto.getThemeCollectionId() > 0) {
            CollectionSubmission collectionSubmission = new CollectionSubmission();
            collectionSubmission.setUserId(forumPostDto.getUserId());
            collectionSubmission.setCollectionId(forumPostDto.getThemeCollectionId());
            collectionSubmission.setPostId(postId);
            collectionSubmission.setStatus(1);
            collectionSubmissionMapper.insert(collectionSubmission);
        }
        return postId;
    }

    @Override
    public boolean update(ForumPostDto forumPostDto) {
        ForumPost forumPost = forumPostStructMapper.dtoToEntity(forumPostDto);

        int updateResult = forumPostMapper.updateById(forumPost);

        boolean updated = updateResult > 0;
        if (!updated) {
            return false;
        }

        // 判断是否有图片数据
        if (forumPostDto.getImages() != null && !forumPostDto.getImages().isEmpty()) {
            int sortOrder = 0;
            // 插入新图片
            QueryWrapper<ForumPostImage> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("post_id", forumPostDto.getId()).orderByDesc("sort_order");
            ForumPostImage forumPostImageLast = forumPostImageMapper.selectOne(queryWrapper);
            if (forumPostImageLast != null) {
                sortOrder = forumPostImageLast.getSortOrder();
            }
            for (MultipartFile image : forumPostDto.getImages()) {
                if (image.getOriginalFilename() != null) {
                    String imageUrl = FileUtils.uploadFile(image, fileUploadConfig.getArticle());
                    ForumPostImage forumPostImage = new ForumPostImage();
                    forumPostImage.setPostId(forumPostDto.getId());
                    forumPostImage.setImageUrl(imageUrl);
                    forumPostImage.setSortOrder(sortOrder++);
                    forumPostImageMapper.insert(forumPostImage);
                }
            }
        }

        // 删除旧类型关联
        QueryWrapper<ForumPostTypeRel> typeRelQueryWrapper = new QueryWrapper<>();
        typeRelQueryWrapper.eq("post_id", forumPostDto.getId());
        forumPostTypeRelMapper.delete(typeRelQueryWrapper);

        // 插入新类型关联
        if (forumPostDto.getTypeIds() != null && !forumPostDto.getTypeIds().isEmpty()) {
            for (Integer typeId : forumPostDto.getTypeIds()) {
                ForumPostTypeRel typeRel = new ForumPostTypeRel();
                typeRel.setPostId(forumPostDto.getId());
                typeRel.setTypeId(typeId);
                forumPostTypeRelMapper.insert(typeRel);
            }
        }
        return true;
    }

    @Override
    public boolean remove(Integer forumPostId) {

        // 删除这个帖子的点赞记录
        QueryWrapper<ForumLike> likeQueryWrapper = new QueryWrapper<>();
        likeQueryWrapper.eq("post_id", forumPostId);
        forumLikeMapper.delete(likeQueryWrapper);

        // 删除这个帖子的收藏记录
        QueryWrapper<ForumCollect> collectQueryWrapper = new QueryWrapper<>();
        collectQueryWrapper.eq("post_id", forumPostId);
        forumCollectMapper.delete(collectQueryWrapper);

        // 删除这个帖子的浏览记录
        QueryWrapper<BrowseHistory> historyQueryWrapper = new QueryWrapper<>();
        historyQueryWrapper.eq("post_id", forumPostId);
        browseHistoryMapper.delete(historyQueryWrapper);

        // 查看是否存在圈子内
        QueryWrapper<TopicCirclePost> topicCirclePostQueryWrapper = new QueryWrapper<>();
        topicCirclePostQueryWrapper.eq("post_id", forumPostId);
        if (topicCirclePostMapper.selectOne(topicCirclePostQueryWrapper) != null) {
            topicCirclePostMapper.delete(topicCirclePostQueryWrapper);
        }

        // 查看是否参与作品征集
        QueryWrapper<CollectionSubmission> collectionSubmissionQueryWrapper = new QueryWrapper<>();
        collectionSubmissionQueryWrapper.eq("post_id", forumPostId);
        if (collectionSubmissionMapper.selectOne(collectionSubmissionQueryWrapper) != null) {
            collectionSubmissionMapper.delete(collectionSubmissionQueryWrapper);
        }

        return forumPostMapper.deleteById(forumPostId) > 0;
    }

    @Override
    public boolean updateStatus(Integer id, Integer status) {
        ForumPost forumPost = forumPostMapper.selectById(id);
        if (forumPost != null) {
            forumPost.setStatus(status);
            return forumPostMapper.updateById(forumPost) > 0;
        }
        return false;
    }

    /**
     * 根据ID和状态获取帖子信息
     */
    @Override
    public ForumPostVo getByIdAndStatus(Integer forumPostId, Integer status) {
        QueryWrapper<ForumPost> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", forumPostId).eq("status", status);
        ForumPost forumPost = forumPostMapper.selectOne(queryWrapper);
        if (forumPost != null) {
            return getForumPostVo(forumPost);
        }
        return null;
    }

    @Override
    public List<ForumPostVo> showList() {
        LambdaQueryWrapper<ForumPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(ForumPost::getStatus, 1)
                .orderByDesc(ForumPost::getCreateTime)
                .last("limit 5");
        List<ForumPost> forumPostList = forumPostMapper.selectList(queryWrapper);
        if (forumPostList != null && !forumPostList.isEmpty()) {
            List<ForumPostVo> forumPostVoList = new ArrayList<>();
            forumPostList.forEach(forumPost -> {
                forumPostVoList.add(getForumPostVo(forumPost));
            });
            return forumPostVoList;
        }
        return Collections.emptyList();
    }

    @Override
    public PageResult<ForumPostVo> listByUserId(Integer userId,QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        Integer status = queryParams.getStatus();

        Page<ForumPost> page = new Page<>(current, size);

        QueryWrapper<ForumPost> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);

        if (status != null) {
            queryWrapper.eq("status",status);
        }

        Page<ForumPost> forumPostPage = forumPostMapper.selectPage(page, queryWrapper);
        List<ForumPostVo> forumPostVoList = new ArrayList<>();
        forumPostPage.getRecords().forEach(forumPost -> {
            forumPostVoList.add(getForumPostVo(forumPost));
        });
        return new PageResult<>(forumPostPage.getTotal(),forumPostPage.getCurrent(),forumPostPage.getSize(),forumPostPage.getPages(),forumPostVoList);
    }

    /**
     * 查询组装帖子信息
     */
    private ForumPostVo getForumPostVo(ForumPost forumPost) {
        ForumPostVo forumPostVo = forumPostStructMapper.entityToVo(forumPost);
        // 获取帖子作者
        forumPostVo.setUser(userService.getById(forumPost.getUserId()));

        // 获取帖子图片
        List<ForumPostImageVo> imageVoList = forumPostImageService.getListByPostId(forumPost.getId());
        forumPostVo.setImages(imageVoList);

        // 查询帖子类型 （后续优化考虑链表查询，这里是分步查询：1.先查中间表；2.根据查询出的中间表查询）
        List<ForumPostTypeRel> forumPostTypeRelList = forumPostTypeRelService.getByPostId(forumPost.getId());
        forumPostTypeRelList.forEach(forumPostTypeRel -> {
            ForumPostTypeVo forumPostTypeVo = forumPostTypeService.getById(forumPostTypeRel.getTypeId());
            forumPostVo.getTypes().add(forumPostTypeVo);
        });

        return forumPostVo;
    }


}
