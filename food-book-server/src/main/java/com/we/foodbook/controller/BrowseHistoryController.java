package com.we.foodbook.controller;

import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.service.BrowseHistoryService;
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

@Api(tags = "浏览历史管理")
@Slf4j
@RestController
@RequestMapping("/browseHistory")
public class BrowseHistoryController {

    @Autowired
    private BrowseHistoryService browseHistoryService;

    @ApiOperation("根据用户ID获取浏览历史列表")
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/list/{userId}")
    public R listByUserId(@PathVariable("userId") @Valid Integer userId, @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", browseHistoryService.listByUserId(userId,queryParams));
        } catch (Exception e) {
            log.error("查询失败：{}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

    @ApiOperation("添加浏览历史")
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{postId}/{userId}")
    public R add(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            browseHistoryService.add(postId, userId);
            return R.ok();
        } catch (Exception e) {
            log.error("添加浏览历史失败", e);
            return R.error();
        }
    }

    @ApiOperation("删除浏览历史")
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{postId}/{userId}")
    public R remove(@PathVariable("postId") @Valid Integer postId, @PathVariable("userId") @Valid Integer userId) {
        try {
            return browseHistoryService.removeByPostIdAndUserId(postId, userId) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败：{}", e.getMessage());
            return R.error().message("删除失败");
        }
    }


}
