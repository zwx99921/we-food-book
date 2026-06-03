package com.we.foodbook.controller;

import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.service.ForumCollectService;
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
 * @date 2026-04-17
 * @description TODO
 */

@Api(tags = "帖子收藏管理")
@Slf4j
@RestController
@RequestMapping("/forumCollect")
public class ForumCollectController {

    @Autowired
    private ForumCollectService forumCollectService;


    @ApiOperation("根据用户ID获取收藏列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/list/{userId}")
    public R listByUserId(@PathVariable("userId") @Valid Integer userId, @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", forumCollectService.listByUserId(userId,queryParams));
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

    @ApiOperation("查询收藏帖子数")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/count/{postId}")
    public R count(@PathVariable("postId") @Valid Integer postId) {
        try {
            return R.ok().data("count", forumCollectService.countByPostId(postId));
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

    @ApiOperation("查询用户是否收藏帖子")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/isCollect/{postId}/{userId}")
    public R isCollect(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            boolean isCollect = forumCollectService.isCollect(postId, userId);
            return  R.ok().data("isCollect", isCollect);
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }


    @ApiOperation("收藏/取消收藏帖子")
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/toggleCollect/{postId}/{userId}")
    public R toggleCollect(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
       try {
           return forumCollectService.toggleCollect(postId, userId) ? R.ok().message("操作成功") : R.error().message("操作失败");
       } catch (Exception e) {
           log.error("操作失败：{}", e.getMessage());
           return R.error().message("操作失败");
       }
    }

    @ApiOperation("删除帖子")
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{postId}/{userId}")
    public R remove(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            return forumCollectService.removeByPostIdAndUserId(postId,userId) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败：{}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

}
