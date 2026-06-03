package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.CarouselDto;
import com.we.foodbook.model.po.Carousel;
import com.we.foodbook.model.vo.CarouselVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 轮播图表 服务类
 */

public interface CarouselService extends IService<Carousel> {

    PageResult<CarouselVo> pageList(QueryParams queryParams);

    CarouselVo getById(Integer carouselId);

    boolean save(CarouselDto carouselDto);

    boolean update(CarouselDto carouselDto);

    boolean remove(Integer carouselId);

    List<CarouselVo> showList();
}
