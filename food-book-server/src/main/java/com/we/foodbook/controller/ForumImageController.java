package com.we.foodbook.controller;

import com.we.foodbook.common.R;
import com.we.foodbook.service.ForumPostImageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-19
 * @description TODO
 */

@Api(tags = "论坛图片管理")
@Slf4j
@RestController
@RequestMapping("/forumImage")
public class ForumImageController {

    @Autowired
    private ForumPostImageService forumPostImageService;


    @ApiOperation("删除")
    @PreAuthorize("hasAnyRole('USER')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        try {
           return forumPostImageService.removeById(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

}
