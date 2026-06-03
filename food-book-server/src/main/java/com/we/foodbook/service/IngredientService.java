package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.IngredientDto;
import com.we.foodbook.model.po.Ingredient;
import com.we.foodbook.model.vo.IngredientVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 食材表 服务类
 */

public interface IngredientService extends IService<Ingredient> {

    PageResult<IngredientVo> pageList(QueryParams queryParams);

    IngredientVo getById(Integer ingredientId);

    boolean save(IngredientDto ingredientDto);

    boolean update(IngredientDto ingredientDto);

    boolean remove(Integer ingredientId);

    List<IngredientVo> showList();
}
