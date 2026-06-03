package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.dto.ThemeCollectionDto;
import com.we.foodbook.model.vo.ThemeCollectionVo;
import com.we.foodbook.service.ThemeCollectionService;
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
 * @description 主题作品征集表 前端控制器
 */

@Api(tags = "主题作品征集管理")
@Slf4j
@RestController
@RequestMapping("/themeCollection")
public class ThemeCollectionController {
    @Autowired
    private ThemeCollectionService themeCollectionService;

    /**
     * 获取列表
     */
    @ApiOperation("获取列表")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/list")
    public R list(@Valid QueryParams queryParams) {
        try {
            PageResult<ThemeCollectionVo> pageResult = themeCollectionService.pageList(queryParams);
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
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public R getById(@PathVariable Integer id) {
        try {
            ThemeCollectionVo themeCollectionVo = themeCollectionService.getById(id);
            return R.ok().data("themeCollection", themeCollectionVo);
        } catch (Exception e) {
            log.error("根据ID查询失败: {}", e.getMessage());
            return R.error().message("根据ID查询失败");
        }
    }

    /**
     * 添加
     */
    @ApiOperation("添加")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public R add(@RequestBody @Valid ThemeCollectionDto themeCollectionDto) {
        try {
            return themeCollectionService.save(themeCollectionDto) ? R.ok().message("添加成功") : R.error().message("添加失败");
        } catch (Exception e) {
            log.error("添加失败: {}", e.getMessage());
            return R.error().message("添加失败");
        }
    }

    /**
     * 修改
     */
    @ApiOperation("修改")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping
    public R update(@RequestBody @Valid ThemeCollectionDto themeCollectionDto) {
        try {
            return themeCollectionService.update(themeCollectionDto) ? R.ok().message("修改成功") : R.error().message("修改失败");
        } catch (Exception e) {
            log.error("修改失败: {}", e.getMessage());
            return R.error().message("修改失败");
        }
    }

    /**
     * 删除
     */
    @ApiOperation("删除消息")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        try {
            return themeCollectionService.remove(id) ? R.ok().message("删除成功") : R.error().message("删除失败");
        } catch (Exception e) {
            log.error("删除失败: {}", e.getMessage());
            return R.error().message("删除失败");
        }
    }


}
