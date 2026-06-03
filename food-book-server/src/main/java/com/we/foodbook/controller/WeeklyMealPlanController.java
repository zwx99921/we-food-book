package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.WeeklyMealPlanDto;
import com.we.foodbook.model.vo.WeeklyMealPlanVo;
import com.we.foodbook.service.WeeklyMealPlanService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description 周食计划管理
 */

@Api(tags = "周食计划管理")
@Slf4j
@RestController
@RequestMapping("/weeklyMealPlan")
@Validated
public class WeeklyMealPlanController {

    @Autowired
    private WeeklyMealPlanService weeklyMealPlanService;

    /**
     * 获取列表
     */
    @ApiOperation("获取列表")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/list")
    public R list(@Valid QueryParams queryParams) {
        try {
            PageResult<WeeklyMealPlanVo> pageResult = weeklyMealPlanService.pageList(queryParams);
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
            WeeklyMealPlanVo weeklyMealPlanVo = weeklyMealPlanService.getById(id);
            return R.ok().data("weeklyMealPlan", weeklyMealPlanVo);
        } catch (Exception e) {
            log.error("根据ID查询失败: {}", e.getMessage());
            return R.error().message("根据ID查询失败");
        }
    }

    /**
     * 新增
     */
    @ApiOperation("新增周食计划")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public R create(@Valid @RequestBody WeeklyMealPlanDto dto) {
        try {
            return weeklyMealPlanService.create(dto) ? R.ok().message("新增成功") : R.error().message("新增失败");
        } catch (Exception e) {
            log.error("新增失败: {}", e.getMessage());
            return R.error().message("新增失败: " + e.getMessage());
        }
    }

    /**
     * 修改
     */
    @ApiOperation("修改周食计划")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping
    public R update(@Valid @RequestBody WeeklyMealPlanDto dto) {
        try {
            return weeklyMealPlanService.update(dto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败: " + e.getMessage());
        }
    }

    /**
     * 删除
     */
    @ApiOperation("删除周食计划")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public R remove(@PathVariable Integer id) {
        try {
            return weeklyMealPlanService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败: " + e.getMessage());
        }
    }

    // ==================================================================================================================

    @ApiOperation("获取所有周食计划")
    @GetMapping("/showList")
    public R showList() {
        try {
            List<WeeklyMealPlanVo> weeklyMealPlanVos = weeklyMealPlanService.showList();
            return R.ok().data("list", weeklyMealPlanVos);
        } catch (Exception e) {
            log.error("获取所有周食计划失败: {}", e.getMessage());
            return R.error().message("获取所有周食计划失败");
        }
    }

}
