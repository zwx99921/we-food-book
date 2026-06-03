package com.we.foodbook.controller;

import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.common.R;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.TopicCirclePostService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-15
 * @description TODO
 */

@Api(tags = "话题圈帖子管理")
@Slf4j
@RestController
@RequestMapping("/topicCirclePost")
public class TopicCirclePostController {

    @Autowired
    private TopicCirclePostService topicCirclePostService;

    @ApiOperation("获取圈子帖子列表")
    @GetMapping("/posts/{circleId}/query")
    public R listPosts(
            @PathVariable("circleId") Integer circleId,
            @Valid QueryParams queryParams) {
        try {
            PageResult<ForumPostVo> pageResult = topicCirclePostService.listByCircleId(circleId, queryParams);
            return R.ok().data("list", pageResult);
        } catch (Exception e) {
            log.error("获取列表失败, circleId: {}, params: {}", circleId, queryParams, e);
            return R.error().message("获取列表失败");
        }
    }

}
