package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.ForumCommentDto;
import com.we.foodbook.model.vo.ForumCommentVo;
import com.we.foodbook.service.ForumCommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-15
 * @description 帖子评论管理
 */

@Api(tags = "帖子评论管理")
@Slf4j
@RestController
@RequestMapping("/forumComment")
public class ForumCommentController {

    @Autowired
    private ForumCommentService forumCommentService;

    @ApiOperation("根据帖子ID分页查询评论列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/list/{postId}")
    public R list(@PathVariable Integer postId, @Valid QueryParams queryParams) {
        try {
            PageResult<ForumCommentVo> pageResult = forumCommentService.pageListByPostId(queryParams, postId);
            return R.ok().data("list", pageResult);
        } catch (Exception e) {
            log.error("获取评论列表失败: {}", e.getMessage());
            return R.error().message("获取评论列表失败");
        }
    }

    @ApiOperation("获取子评论列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/children/{parentCommentId}")
    public R getChildren(@PathVariable Integer parentCommentId, @Valid QueryParams queryParams) {
        try {
            PageResult<ForumCommentVo> children = forumCommentService.getAllChildrenByParentId(parentCommentId,queryParams);
            return R.ok().data("children", children);
        } catch (Exception e) {
            log.error("获取子评论失败: {}", e.getMessage());
            return R.error().message("获取子评论失败");
        }
    }

    // 获取帖子总评论数
    @ApiOperation("获取帖子总评论数")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/count/{postId}")
    public R getTotalCommentCount(@PathVariable Integer postId) {
        try {
            return R.ok().data("count", forumCommentService.getTotalCommentCount(postId));
        } catch (Exception e) {
            log.error("获取帖子总评论数失败: {}", e.getMessage());
            return R.error().message("获取帖子总评论数失败");
        }
    }

    @ApiOperation("添加评论")
    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public R add(@RequestBody @Valid ForumCommentDto commentDto) {
        try {
            return forumCommentService.addComment(commentDto)
                    ? R.ok().message("评论成功") 
                    : R.error().message("评论失败");
        } catch (Exception e) {
            log.error("添加评论失败: {}", e.getMessage());
            return R.error().message("添加评论失败");
        }
    }

    @ApiOperation("置顶/取消置顶评论")
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/top/{commentId}")
    public R toggleTop(@PathVariable Integer commentId) {
        try {
            return forumCommentService.toggleTop(commentId)
                    ? R.ok().message("操作成功") 
                    : R.error().message("操作失败");
        } catch (Exception e) {
            log.error("置顶评论失败: {}", e.getMessage());
            return R.error().message("操作失败");
        }
    }

    @ApiOperation("删除评论")
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{commentId}")
    public R remove(@PathVariable Integer commentId) {
        try {
            return forumCommentService.removeById(commentId)
                    ? R.ok().message("删除成功")
                    : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除评论失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }
}
