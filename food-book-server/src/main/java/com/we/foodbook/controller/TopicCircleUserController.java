package com.we.foodbook.controller;

import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.service.TopicCircleUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-15
 * @description TODO
 */

@Api(tags = "话题圈用户管理")
@Slf4j
@RestController
@RequestMapping("/topicCircleUser")
public class TopicCircleUserController {

    @Autowired
    private TopicCircleUserService topicCircleUserService;

    @ApiOperation("获取用户列表")
    @GetMapping("/list/{circleId}")
    public R list(@PathVariable("circleId") Integer circleId, @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", topicCircleUserService.listByCircleId(circleId,queryParams));
        } catch (Exception e) {
            log.error("获取用户列表失败, circleId: {}", circleId, e);
            return R.error().message("获取用户列表失败");
        }
    }

    @ApiOperation("添加用户")
    @PostMapping("/{circleId}/{userId}")
    public R add(@PathVariable("circleId") @Valid Integer circleId, @PathVariable("userId") @Valid Integer userId) {
        try {
            return topicCircleUserService.addUser(circleId, userId) ? R.ok().message("添加成功") : R.error().message("添加失败");
        } catch (Exception e) {
            log.error("添加用户失败, circleId: {}, userId: {}", circleId, userId, e);
            return R.error().message("添加用户失败");
        }
    }

    @ApiOperation("移除用户")
    @DeleteMapping("/{circleId}/{userId}")
    public R remove(@PathVariable("circleId") Integer circleId, @PathVariable("userId") Integer userId) {
        try {
            return topicCircleUserService.removeUser(circleId, userId) ? R.ok().message("移除成功") : R.error().message("移除失败");
        } catch (Exception e) {
            log.error("移除用户失败, circleId: {}, userId: {}", circleId, userId, e);
            return R.error().message("移除用户失败");
        }
    }

    @ApiOperation("获取用户")
    @GetMapping("/user/{circleId}/{userId}")
    public R user(@PathVariable("circleId") Integer circleId, @PathVariable("userId") Integer userId) {
        try {
            return R.ok().data("user", topicCircleUserService.getUserByCircleIdAndUserId(circleId, userId));
        } catch (Exception e) {
            log.error("获取用户失败, circleId: {}, userId: {}", circleId, userId, e);
            return R.error().message("获取用户失败");
        }
    }

    @ApiOperation("检查用户是否在话题圈")
    @GetMapping("/check/{circleId}/{userId}")
    public R check(@PathVariable("circleId") Integer circleId, @PathVariable("userId") Integer userId) {
        try {
            return R.ok().data("isIn", topicCircleUserService.getUserByCircleIdAndUserId(circleId, userId) != null);
        } catch (Exception e) {
            log.error("检查用户是否在话题圈失败, circleId: {}, userId: {}", circleId, userId, e);
            return R.error().message("检查用户是否在话题圈失败");
        }
    }

}
