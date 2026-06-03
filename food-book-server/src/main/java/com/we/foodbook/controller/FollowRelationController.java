package com.we.foodbook.controller;

import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.service.FollowRelationService;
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

@Api(tags = "关注关系管理")
@Slf4j
@RestController
@RequestMapping("/followRelation")
public class FollowRelationController {

    @Autowired
    private FollowRelationService followRelationService;

    @ApiOperation("获取关注列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/following/{userId}")
    public R getFollowingList(@PathVariable("userId") @Valid Integer userId,
                              @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", followRelationService.getFollowingList(userId,queryParams));
        } catch (Exception e) {
            log.error("获取关注列表失败：{}", e.getMessage());
            return R.error().message("获取关注列表失败");
        }
    }

    @ApiOperation("获取粉丝列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/follower/{userId}")
    public R getFollowerList(@PathVariable("userId") @Valid Integer userId,
                             @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", followRelationService.getFollowerList(userId,queryParams));
        } catch (Exception e) {
            log.error("获取粉丝列表失败：{}", e.getMessage());
            return R.error().message("获取粉丝列表失败");
        }
    }

    @ApiOperation("获取关注数量")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/following/count/{userId}")
    public R getFollowingCount(@PathVariable("userId") @Valid Integer userId) {
        try {
            return R.ok().data("count", followRelationService.getFollowingCount(userId));
        } catch (Exception e) {
            log.error("获取关注数量失败：{}", e.getMessage());
            return R.error().message("获取关注数量失败");
        }
    }

    @ApiOperation("获取粉丝数量")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/follower/count/{userId}")
    public R getFollowerCount(@PathVariable("userId") @Valid Integer userId) {
        try {
            return R.ok().data("count", followRelationService.getFollowerCount(userId));
        } catch (Exception e) {
            log.error("获取粉丝数量失败：{}", e.getMessage());
            return R.error().message("获取粉丝数量失败");
        }
    }



    @ApiOperation("是否关注")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/isFollow/{followerId}/{followingId}")
    public R isFollow(@PathVariable("followerId") @Valid Integer followerId, @PathVariable("followingId") @Valid Integer followingId) {
        try {
            boolean isFollow = followRelationService.isFollow(followerId, followingId);
            return R.ok().data("isFollow", isFollow);
        } catch (Exception e) {
            log.error("判断是否关注失败：{}", e.getMessage());
            return R.error().message("判断是否关注失败");
        }
    }

    @ApiOperation("关注/取消关注")
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/toggleFollow/{followerId}/{followingId}")
    public R toggleFollow(@PathVariable("followerId") @Valid Integer followerId, @PathVariable("followingId") @Valid Integer followingId) {
        try {
            return followRelationService.toggleFollow(followerId, followingId)?R.ok().message("关注成功") : R.error().message("关注失败");
        } catch (Exception e) {
            log.error("关注失败：{}", e.getMessage());
            return R.error().message("关注失败");
        }
    }

}
