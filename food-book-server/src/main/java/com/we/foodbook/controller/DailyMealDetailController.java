package com.we.foodbook.controller;

import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.DailyMealDetailDto;
import com.we.foodbook.service.DailyMealDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Api(tags = "每日食谱")
@Slf4j
@RestController
@RequestMapping("/dailyMealDetail")
public class DailyMealDetailController {

    @Autowired
    private DailyMealDetailService dailyMealDetailService;

    @ApiOperation("获取详情列表")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/list/{weekPlanId}")
    public R list(@PathVariable("weekPlanId") Integer weekPlanId) {
        try {
            return R.ok().data("list", dailyMealDetailService.listByWeeklyPlanId(weekPlanId));
        } catch (Exception e) {
            log.error("获取详情列表失败", e);
            return R.error().message("获取详情列表失败");
        }
    }

    @ApiOperation("根据ID查询详情")
    @GetMapping("/{id}")
    public R getById(@PathVariable("id") Integer id) {
        try {
            return R.ok().data("dailyMealDetail", dailyMealDetailService.getById(id));
        } catch (Exception e) {
            log.error("根据ID查询详情失败", e);
            return R.error().message("根据ID查询详情失败");
        }
    }

    @ApiOperation("新增")
    @PostMapping
    public R create(@RequestBody DailyMealDetailDto dailyMealDetailDto) {
        try {
            return dailyMealDetailService.create(dailyMealDetailDto) ? R.ok().message("保存成功") : R.error().message("保存失败");
        } catch (Exception e) {
            log.error("保存每日吃啥详情失败", e);
            return R.error().message("保存每日吃啥详情失败");
        }
    }

    @ApiOperation("修改")
    @PutMapping
    public R update(@RequestBody DailyMealDetailDto dailyMealDetailDto) {
        try {
            return dailyMealDetailService.update(dailyMealDetailDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改每日吃啥详情失败", e);
            return R.error().message("修改每日吃啥详情失败");
        }
    }

    @ApiOperation("删除")
    @DeleteMapping("/{id}")
    public R remove(@PathVariable("id") Integer id) {
        try {
            return dailyMealDetailService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除每日吃啥详情失败", e);
            return R.error().message("删除每日吃啥详情失败");
        }
    }

}
