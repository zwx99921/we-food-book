package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapstruct.ThemeCollectionStructMapper;
import com.we.foodbook.model.dto.ThemeCollectionDto;
import com.we.foodbook.model.po.ThemeCollection;
import com.we.foodbook.mapper.ThemeCollectionMapper;
import com.we.foodbook.model.vo.ThemeCollectionVo;
import com.we.foodbook.service.ThemeCollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 主题作品征集表 服务实现类
 */

@Service
public class ThemeCollectionServiceImpl extends ServiceImpl<ThemeCollectionMapper, ThemeCollection> implements ThemeCollectionService {
    @Autowired
    private ThemeCollectionMapper themeCollectionMapper;

    @Autowired
    private ThemeCollectionStructMapper themeCollectionStructMapper;

    @Override
    public PageResult<ThemeCollectionVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();

        Integer status = queryParams.getStatus();

        Page<ThemeCollection> page = new Page<>(current, size);
        LambdaQueryWrapper<ThemeCollection> queryWrapper = new LambdaQueryWrapper<>();

        if (status != null) {
            queryWrapper.eq(ThemeCollection::getStatus, status);
        }

        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like(ThemeCollection::getTitle, keyword);
        }

        queryWrapper.orderByDesc(ThemeCollection::getCreateTime);

        Page<ThemeCollection> themeCollectionPage = themeCollectionMapper.selectPage(page, queryWrapper);
        List<ThemeCollectionVo> themeCollectionVoList = themeCollectionStructMapper.entityToVoList(themeCollectionPage.getRecords());

        PageResult<ThemeCollectionVo> pageResult = new PageResult<>();
        pageResult.setTotal(themeCollectionPage.getTotal());
        pageResult.setCurrent(themeCollectionPage.getCurrent());
        pageResult.setPages(themeCollectionPage.getPages());
        pageResult.setRecords(themeCollectionVoList);
        return pageResult;
    }

    @Override
    public ThemeCollectionVo getById(Integer themeCollectionId) {
        QueryWrapper<ThemeCollection> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", themeCollectionId);
        ThemeCollection themeCollection = themeCollectionMapper.selectOne(queryWrapper);
        if (themeCollection != null) {
            return themeCollectionStructMapper.entityToVo(themeCollection);
        }
        return null;
    }

    @Override
    public boolean save(ThemeCollectionDto themeCollectionDto) {
        ThemeCollection themeCollection = themeCollectionStructMapper.dtoToEntity(themeCollectionDto);
        return themeCollectionMapper.insert(themeCollection) > 0;
    }

    @Override
    public boolean update(ThemeCollectionDto themeCollectionDto) {
        ThemeCollection themeCollection = themeCollectionStructMapper.dtoToEntity(themeCollectionDto);
        return themeCollectionMapper.updateById(themeCollection) > 0;
    }

    @Override
    public boolean remove(Integer themeCollectionId) {
        return themeCollectionMapper.deleteById(themeCollectionId) > 0;
    }

    @Override
    public List<ThemeCollectionVo> showList() {
        LambdaQueryWrapper<ThemeCollection> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(ThemeCollection::getStatus, 1)
                .orderByDesc(ThemeCollection::getCreateTime)
                .last("limit 2");
        List<ThemeCollection> themeCollectionList = themeCollectionMapper.selectList(queryWrapper);
        if (themeCollectionList != null && !themeCollectionList.isEmpty()) {
            return themeCollectionStructMapper.entityToVoList(themeCollectionList);
        }
        return Collections.emptyList();
    }
}
