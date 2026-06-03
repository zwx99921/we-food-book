package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.vo.CollectionSubmissionVo;
import com.we.foodbook.service.CollectionSubmissionService;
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
 * @date 2026-04-10
 * @description TODO
 */

@Api(tags = "主题作品征集管理")
@Slf4j
@RestController
@RequestMapping("/collectionSubmission")
public class CollectionSubmissionController {

    @Autowired
    private CollectionSubmissionService collectionSubmissionService;

    @ApiOperation("根据征集主题ID获取帖子列表")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/list/{collectionId}")
    public R list(@Valid QueryParams queryParams, @PathVariable("collectionId") Integer collectionId) {
        try {
            PageResult<CollectionSubmissionVo> pageResult = collectionSubmissionService.pageListByCollectionId(queryParams, collectionId);
            return R.ok().data("list", pageResult);
        } catch (Exception e) {
            log.error("获取列表失败: {}", e.getMessage());
            return R.error().message("获取列表失败");
        }
    }

    // 审核帖子
    @ApiOperation("审核帖子")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/audit/{id}/{status}")
    public R audit(@PathVariable("id") Integer id, @PathVariable("status") Integer status) {
        try {
            return collectionSubmissionService.audit(id, status) ? R.ok().message("审核成功") : R.error().message("审核失败");
        } catch (Exception e) {
            log.error("审核失败: {}", e.getMessage());
            return R.error().message("审核失败");
        }
    }

}
