package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.ThemeCollectionDto;
import com.we.foodbook.model.po.ThemeCollection;
import com.we.foodbook.model.vo.ThemeCollectionVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 主题作品征集表 服务类
 */

public interface ThemeCollectionService extends IService<ThemeCollection> {

    PageResult<ThemeCollectionVo> pageList(QueryParams queryParams);

    ThemeCollectionVo getById(Integer themeCollectionId);

    boolean save(ThemeCollectionDto themeCollectionDto);

    boolean update(ThemeCollectionDto themeCollectionDto);

    boolean remove(Integer themeCollectionId);

    List<ThemeCollectionVo> showList();
}
