package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.ForumCommentMapper;
import com.we.foodbook.mapstruct.ForumCommentStructMapper;
import com.we.foodbook.model.dto.ForumCommentDto;
import com.we.foodbook.model.po.ForumComment;
import com.we.foodbook.model.vo.ForumCommentVo;
import com.we.foodbook.model.vo.UserVo;
import com.we.foodbook.service.ForumCommentService;
import com.we.foodbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 论坛评论表 服务实现类
 */

@Service
public class ForumCommentServiceImpl extends ServiceImpl<ForumCommentMapper, ForumComment> implements ForumCommentService {

    @Autowired
    private ForumCommentStructMapper forumCommentStructMapper;
    
    @Autowired
    private UserService userService;

    @Override
    public Long getTotalCommentCount(Integer postId) {
        // 获取所有评论总数（包括子评论）
        return this.count(new LambdaQueryWrapper<ForumComment>().eq(ForumComment::getPostId, postId));
    }

    @Override
    public PageResult<ForumCommentVo> pageListByPostId(QueryParams queryParams, Integer postId) {

        LambdaQueryWrapper<ForumComment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumComment::getPostId, postId)
                .eq(ForumComment::getParentCommentId, 0)
                .orderByDesc(ForumComment::getIsTop)
                .orderByDesc(ForumComment::getCreateTime);

        Page<ForumComment> page = new Page<>(queryParams.getCurrent(), queryParams.getSize());
        Page<ForumComment> commentPage = this.page(page, queryWrapper);

        List<ForumCommentVo> voList = forumCommentStructMapper.toVoList(commentPage.getRecords());

        for (ForumCommentVo vo : voList) {
            fillUserInfo(vo);
            // 统计所有层级的子评论总数
            List<Integer> allChildIds = getAllChildCommentIds(vo.getId());
            vo.setChildrenCount(allChildIds.size());
        }

        PageResult<ForumCommentVo> pageResult = new PageResult<>();
        pageResult.setRecords(voList);
        pageResult.setTotal(commentPage.getTotal());
        pageResult.setCurrent(commentPage.getCurrent());
        pageResult.setSize(commentPage.getSize());

        return pageResult;
    }

    /**
     * 分页获取某条评论的所有子评论（平铺展示，包括所有层级）
     * @param parentCommentId 父评论ID
     * @param queryParams 分页参数
     * @return 分页结果
     */
    @Override
    public PageResult<ForumCommentVo> getAllChildrenByParentId(Integer parentCommentId, QueryParams queryParams) {

        Integer current = queryParams.getCurrent();
        Integer size = queryParams.getSize();

        // 递归获取所有层级的子评论ID
        List<Integer> allChildIds = getAllChildCommentIds(parentCommentId);

        if (allChildIds.isEmpty()) {
            PageResult<ForumCommentVo> emptyResult = new PageResult<>();
            emptyResult.setRecords(new java.util.ArrayList<>());
            emptyResult.setTotal(0L);
            emptyResult.setCurrent((long) current);
            emptyResult.setSize((long) size);
            return emptyResult;
        }

        // 分页处理
        int total = allChildIds.size();
        int fromIndex = (current - 1) * size;
        int toIndex = Math.min(fromIndex + size, total);

        if (fromIndex >= total) {
            PageResult<ForumCommentVo> emptyResult = new PageResult<>();
            emptyResult.setRecords(new java.util.ArrayList<>());
            emptyResult.setTotal((long) total);
            emptyResult.setCurrent((long) current);
            emptyResult.setSize((long) size);
            return emptyResult;
        }

        List<Integer> pageIds = allChildIds.subList(fromIndex, toIndex);

        // 根据ID列表查询评论
        LambdaQueryWrapper<ForumComment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(ForumComment::getId, pageIds).orderByAsc(ForumComment::getCreateTime);
        
        List<ForumComment> comments = this.list(queryWrapper);
        List<ForumCommentVo> voList = forumCommentStructMapper.toVoList(comments);

        // 填充用户信息
        for (ForumCommentVo vo : voList) {
            fillUserInfo(vo);
        }

        // 封装分页结果
        PageResult<ForumCommentVo> pageResult = new PageResult<>();
        pageResult.setRecords(voList);
        pageResult.setTotal((long) total);
        pageResult.setCurrent((long) current);
        pageResult.setSize((long) size);

        return pageResult;
    }

    /**
     * 递归获取所有层级的子评论ID
     * @param parentCommentId 父评论ID
     * @return 所有子评论ID列表（按时间顺序）
     */
    private List<Integer> getAllChildCommentIds(Integer parentCommentId) {
        List<Integer> result = new java.util.ArrayList<>();
        collectChildCommentIds(parentCommentId, result);
        return result;
    }

    /**
     * 递归收集子评论ID
     * @param parentCommentId 父评论ID
     * @param result 结果列表
     */
    private void collectChildCommentIds(Integer parentCommentId, List<Integer> result) {
        LambdaQueryWrapper<ForumComment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ForumComment::getParentCommentId, parentCommentId)
                    .orderByAsc(ForumComment::getCreateTime);
        
        List<ForumComment> children = this.list(queryWrapper);
        
        for (ForumComment child : children) {
            result.add(child.getId());
            // 递归获取子评论的子评论
            collectChildCommentIds(child.getId(), result);
        }
    }

    private void fillUserInfo(ForumCommentVo vo) {
        if (vo.getUserId() != null) {
            UserVo userVo = userService.getById(vo.getUserId());
            if (userVo != null) {
                vo.setUser(userVo);
            }
        }

        if (vo.getParentCommentId() != null && vo.getParentCommentId() > 0) {
            ForumComment parentComment = this.getById(vo.getParentCommentId());
            if (parentComment != null && parentComment.getUserId() != null) {
                UserVo replyUserVo = userService.getById(parentComment.getUserId());
                if (replyUserVo != null) {
                    vo.setReplyToUser(replyUserVo);
                }
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean toggleTop(Integer commentId) {
        ForumComment comment = this.getById(commentId);
        if (comment == null) {
            return false;
        }
        
        comment.setIsTop(comment.getIsTop() == 1 ? 0 : 1);
        return this.updateById(comment);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addComment(ForumCommentDto commentDto) {
        ForumComment comment = forumCommentStructMapper.toPo(commentDto);

        if (comment.getParentCommentId() == null || comment.getParentCommentId() == 0) {
            comment.setParentCommentId(0);
        }

        return this.save(comment);
    }
}
