package com.we.foodbook.controller;

import com.we.foodbook.common.R;
import com.we.foodbook.service.ForumPostTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@Api(tags = "帖子类型管理")
@Slf4j
@RestController
@RequestMapping("/forumPostType")
public class ForumPostTypeController {

    @Autowired
    private ForumPostTypeService forumPostTypeService;

    @ApiOperation("查询帖子类型列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/list")
    public R list() {
        try {
            return R.ok().data("list", forumPostTypeService.list());
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }


}
