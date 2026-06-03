package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.ForumPostDto;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.ForumPostService;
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
 * @date 2026-04-06
 * @description 论坛帖子表 前端控制器
 */

@Api(tags = "论坛帖子管理")
@Slf4j
@RestController
@RequestMapping("/forumPost")
public class ForumPostController {

    @Autowired
    private ForumPostService forumPostService;

    /**
     * 获取列表
     */
    @ApiOperation("获取列表")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/list")
    public R list(@Valid QueryParams queryParams) {
        try {
            PageResult<ForumPostVo> pageResult = forumPostService.pageList(queryParams);
            return R.ok().data("list", pageResult);
        } catch (Exception e) {
            log.error("获取列表失败: {}", e.getMessage());
            return R.error().message("获取列表失败");
        }
    }

    /**
     * 根据id查询
     */
    @ApiOperation("根据id查询")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{id}")
    public R getById(@PathVariable Integer id) {
        try {
            ForumPostVo forumPostVo = forumPostService.getById(id);
            return R.ok().data("forumPost", forumPostVo);
        } catch (Exception e) {
            log.error("根据ID查询失败: {}", e.getMessage());
            return R.error().message("根据ID查询失败");
        }
    }

    /**
     * 新增
     */
    @ApiOperation("新增")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping
    public R create(@ModelAttribute @Valid ForumPostDto forumPostDto) {
        try {
            int forumPostId = forumPostService.save(forumPostDto);
            return forumPostId > 0 ? R.ok().message("新增成功").data("id", forumPostId) : R.error().message("新增失败");
        } catch (Exception e) {
            log.error("新增失败: {}", e.getMessage());
            return R.error().message("新增失败");
        }
    }

    @ApiOperation("修改状态")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/{status}")
    public R updateStatus(@PathVariable Integer id, @PathVariable Integer status) {
        try {
            return forumPostService.updateStatus(id, status) ? R.ok().message("修改状态成功") : R.error().message("修改状态失败");
        } catch (Exception e) {
            log.error("修改状态失败: {}", e.getMessage());
            return R.error().message("修改状态失败");
        }
    }

    @ApiOperation("修改")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PutMapping
    public R update(@ModelAttribute @Valid ForumPostDto forumPostDto) {
        try {
            return forumPostService.update(forumPostDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    @ApiOperation("删除")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        try {
            return forumPostService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

    @ApiOperation("获取用户帖子列表")
    @GetMapping("/user/{userId}")
    public R listByUserId( @PathVariable("userId") @Valid Integer userId,@Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", forumPostService.listByUserId(userId,queryParams));
        } catch (Exception e) {
            log.error("获取列表失败: {}", e.getMessage());
            return R.error().message("获取列表失败");
        }
    }

}
