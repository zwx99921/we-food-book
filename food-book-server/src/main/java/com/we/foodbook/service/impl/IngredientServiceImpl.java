package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapstruct.IngredientStructMapper;
import com.we.foodbook.model.dto.IngredientDto;
import com.we.foodbook.model.po.Ingredient;
import com.we.foodbook.mapper.IngredientMapper;
import com.we.foodbook.model.vo.IngredientVo;
import com.we.foodbook.service.IngredientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 食材表 服务实现类
 */

@Service
public class IngredientServiceImpl extends ServiceImpl<IngredientMapper, Ingredient> implements IngredientService {

    @Autowired
    private IngredientMapper ingredientMapper;

    @Autowired
    private IngredientStructMapper ingredientStructMapper;

    @Override
    public PageResult<IngredientVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();
        Page<Ingredient> page = new Page<>(current,size);
        LambdaQueryWrapper<Ingredient> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(Ingredient::getName,keyword);

        Page<Ingredient> ingredientPage = ingredientMapper.selectPage(page,queryWrapper);
        List<IngredientVo> ingredientVoList = ingredientStructMapper.entityToVoList(ingredientPage.getRecords());
        PageResult<IngredientVo> pageResult = new PageResult<>();
        pageResult.setTotal(ingredientPage.getTotal());
        pageResult.setCurrent(ingredientPage.getCurrent());
        pageResult.setPages(ingredientPage.getPages());
        pageResult.setRecords(ingredientVoList);
        return pageResult;
    }

    @Override
    public IngredientVo getById(Integer ingredientId) {
        QueryWrapper<Ingredient> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", ingredientId);
        Ingredient ingredient = ingredientMapper.selectOne(queryWrapper);
        if (ingredient != null) {
            return ingredientStructMapper.entityToVo(ingredient);
        }
        return null;
    }

    @Override
    public boolean save(IngredientDto ingredientDto) {
        Ingredient ingredient = ingredientStructMapper.dtoToEntity(ingredientDto);
        return ingredientMapper.insert(ingredient) > 0;
    }

    @Override
    public boolean update(IngredientDto ingredientDto) {
        Ingredient ingredient = ingredientStructMapper.dtoToEntity(ingredientDto);
        return ingredientMapper.updateById(ingredient) > 0;
    }

    @Override
    public boolean remove(Integer ingredientId) {
        return ingredientMapper.deleteById(ingredientId) > 0;
    }

    @Override
    public List<IngredientVo> showList() {
        LambdaQueryWrapper<Ingredient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByDesc(Ingredient::getCreateTime).last("limit 10");

        List<Ingredient> ingredientList = ingredientMapper.selectList(queryWrapper);
        if (ingredientList != null && !ingredientList.isEmpty()) {
            return ingredientStructMapper.entityToVoList(ingredientList);
        }
        return Collections.emptyList();
    }
}
