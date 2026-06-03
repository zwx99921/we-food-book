package com.we.foodbook.controller;

import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.service.ForumLikeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@Api(tags = "帖子点赞管理")
@Slf4j
@RestController
@RequestMapping("/forumLike")
public class ForumLikeController {

    @Autowired
    private ForumLikeService forumLikeService;

    @ApiOperation("查询帖子点赞列表")
    @GetMapping("/list/{userId}")
    public R listByUserId(@PathVariable("userId") @Valid Integer userId, @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", forumLikeService.listByUserId(userId,queryParams));
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

    @ApiOperation("查询帖子点赞数")
    @GetMapping("/count/{postId}")
    public R count(@PathVariable("postId") @Valid Integer postId) {
        try {
            return R.ok().data("count", forumLikeService.countByPostId(postId));
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

    @ApiOperation("查询用户是否点赞帖子")
    @GetMapping("/isLike/{postId}/{userId}")
    public R isLike(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            boolean isLike = forumLikeService.isLike(postId, userId);
            return  R.ok().data("isLike", isLike);
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

    @ApiOperation("点赞/取消点赞帖子")
    @PostMapping("/toggleLike/{postId}/{userId}")
    public R toggleLike(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            return forumLikeService.toggleLike(postId, userId) ? R.ok().message("操作成功") : R.error().message("操作失败");
        } catch (Exception e) {
            log.error("操作失败：{}", e.getMessage());
            return R.error().message("操作失败");
        }
    }

    @ApiOperation("删除帖子")
    @DeleteMapping("/{postId}/{userId}")
    public R remove(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            return forumLikeService.removeByPostIdAndUserId(postId,userId) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败：{}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

}
