package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.CarouselMapper;
import com.we.foodbook.mapstruct.CarouseStructMapper;
import com.we.foodbook.model.dto.CarouselDto;
import com.we.foodbook.model.po.Carousel;
import com.we.foodbook.model.vo.CarouselVo;
import com.we.foodbook.service.CarouselService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 轮播图表 服务实现类
 */

@Service
public class CarouselServiceImpl extends ServiceImpl<CarouselMapper, Carousel> implements CarouselService {

    @Autowired
    private CarouselMapper carouselMapper;

    @Autowired
    private CarouseStructMapper carouseStructMapper;

    @Override
    public PageResult<CarouselVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();
        Page<Carousel> page = new Page<>(current,size);
        LambdaQueryWrapper<Carousel> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper
                .like(Carousel::getTitle, keyword)
                .orderByAsc(Carousel::getSortOrder)
                .orderByDesc(Carousel::getCreateTime);

        Page<Carousel> carouselPage = carouselMapper.selectPage(page,queryWrapper);
        List<CarouselVo> carouselVoList = carouseStructMapper.entityToVoList(carouselPage.getRecords());
        PageResult<CarouselVo> pageResult = new PageResult<>();
        pageResult.setTotal(carouselPage.getTotal());
        pageResult.setCurrent(carouselPage.getCurrent());
        pageResult.setPages(carouselPage.getPages());
        pageResult.setRecords(carouselVoList);
        return pageResult;
    }

    @Override
    public CarouselVo getById(Integer systemNoticeId) {
        LambdaQueryWrapper<Carousel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Carousel::getId, systemNoticeId).orderByAsc(Carousel::getSortOrder).orderByDesc(Carousel::getCreateTime);
        Carousel carousel = carouselMapper.selectOne(queryWrapper);
        if (carousel != null) {
            return carouseStructMapper.entityToVo(carousel);
        }
        return null;
    }

    @Override
    public boolean save(CarouselDto carouselDto) {
        Carousel carousel = carouseStructMapper.dtoToEntity(carouselDto);
        return carouselMapper.insert(carousel) > 0;
    }

    @Override
    public boolean update(CarouselDto carouselDto) {
        Carousel carousel = carouseStructMapper.dtoToEntity(carouselDto);
        return carouselMapper.updateById(carousel) > 0;
    }

    @Override
    public boolean remove(Integer systemNoticeId) {
        return carouselMapper.deleteById(systemNoticeId) > 0;
    }

    @Override
    public List<CarouselVo> showList() {
        LambdaQueryWrapper<Carousel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(Carousel::getStatus, 1)
                .orderByAsc(Carousel::getSortOrder)
                .orderByDesc(Carousel::getCreateTime)
                .last("limit 3");   // 限制查询数量，只看前三

        List<Carousel> carouselList = carouselMapper.selectList(queryWrapper);
        if (carouselList != null && !carouselList.isEmpty()) {
            return carouseStructMapper.entityToVoList(carouselList);
        }
        return Collections.emptyList();
    }

}
