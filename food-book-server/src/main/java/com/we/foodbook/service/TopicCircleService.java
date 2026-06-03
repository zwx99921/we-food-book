package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.TopicCircleDto;
import com.we.foodbook.model.po.TopicCircle;
import com.we.foodbook.model.vo.TopicCircleDetailVo;
import com.we.foodbook.model.vo.TopicCircleVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 话题圈表 服务类
 */

public interface TopicCircleService extends IService<TopicCircle> {

    PageResult<TopicCircleVo> pageList(QueryParams queryParams);

    TopicCircleVo getById(Integer topicCircleId);

    int save(TopicCircleDto topicCircleDto);

    boolean update(TopicCircleDto topicCircleDto);

    boolean remove(Integer topicCircleId);

    List<TopicCircleVo> showList(int minPostCount, int minUserCount, int limit);

    PageResult<TopicCircleVo> listByUserId(Integer userId, QueryParams queryParams);

}
