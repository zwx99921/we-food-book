package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.TopicCircleDto;
import com.we.foodbook.model.vo.TopicCircleVo;
import com.we.foodbook.service.TopicCircleService;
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
 * @description 话题圈表 前端控制器
 */

@Api(tags = "话题圈管理")
@Slf4j
@RestController
@RequestMapping("/topicCircle")
public class TopicCircleController {

    @Autowired
    private TopicCircleService topicCircleService;

    /**
     * 获取列表
     */
    @ApiOperation("获取列表")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/list")
    public R list(@Valid QueryParams queryParams) {
        try {
            PageResult<TopicCircleVo> pageResult = topicCircleService.pageList(queryParams);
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
            TopicCircleVo topicCircleVo = topicCircleService.getById(id);
            return R.ok().data("topicCircle", topicCircleVo);
        } catch (Exception e) {
            log.error("根据ID查询失败: {}", e.getMessage());
            return R.error().message("根据ID查询失败");
        }
    }

    /**
     * 添加
     */
    @ApiOperation("添加")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping
    public R add(@RequestBody @Valid TopicCircleDto topicCircleDto) {
        try {
            int topicCircleId = topicCircleService.save(topicCircleDto);
            return topicCircleId > 0 ? R.ok().message("添加成功").data("topicCircleId", topicCircleId) : R.error().message("添加失败");
        } catch (Exception e) {
            log.error("添加失败: {}", e.getMessage());
            return R.error().message("添加失败");
        }
    }

    /**
     * 修改
     */
    @ApiOperation("修改")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PutMapping
    public R update(@RequestBody @Valid TopicCircleDto topicCircleDto) {
        try {
            return topicCircleService.update(topicCircleDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    /**
     * 删除
     */
    @ApiOperation("删除")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        try {
            return topicCircleService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }

    @ApiOperation("根据用户ID查询")
    @PreAuthorize("hasAnyRole('USER')")
    @GetMapping("/listByUserId/{userId}")
    public R listByUserId(@PathVariable("userId") @Valid Integer userId, @Valid QueryParams queryParams) {
        try {
            return R.ok().data("list", topicCircleService.listByUserId(userId, queryParams));
        } catch (Exception e) {
            log.error("查询失败: {}", e.getMessage());
            return R.error().message("查询失败");
        }
    }

}
