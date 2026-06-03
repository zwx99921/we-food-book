package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.DailyMealDetailMapper;
import com.we.foodbook.mapstruct.DailyMealDetailStructMapper;
import com.we.foodbook.model.dto.DailyMealDetailDto;
import com.we.foodbook.model.po.DailyMealDetail;
import com.we.foodbook.model.vo.DailyMealDetailVo;
import com.we.foodbook.service.DailyMealDetailService;
import com.we.foodbook.service.IngredientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 每日食材明细表 服务实现类
 */

@Slf4j
@Service
public class DailyMealDetailServiceImpl extends ServiceImpl<DailyMealDetailMapper, DailyMealDetail> implements DailyMealDetailService {

    @Autowired
    private DailyMealDetailMapper dailyMealDetailMapper;

    @Autowired
    private DailyMealDetailStructMapper dailyMealDetailStructMapper;

    @Autowired
    private IngredientService ingredientService;

    /**
     * 根据周计划ID查询
     *
     * @param weeklyPlanId 周计划ID
     * @return 列表
     */
    @Override
    public List<DailyMealDetailVo> listByWeeklyPlanId(Integer weeklyPlanId) {

        LambdaQueryWrapper<DailyMealDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(DailyMealDetail::getWeekPlanId, weeklyPlanId)
                .orderByAsc(DailyMealDetail::getPlanDate)       // 按日期升序
                .orderByAsc(DailyMealDetail::getMealType)       // 按餐次升序
                .orderByAsc(DailyMealDetail::getSortOrder);     // 按顺序升序

        List<DailyMealDetail> dailyMealDetails = dailyMealDetailMapper.selectList(queryWrapper);

        List<DailyMealDetailVo> dailyMealDetailVoList = new ArrayList<>();

        dailyMealDetails.forEach(dailyMealDetail -> {
            dailyMealDetailVoList.add(getDailyMealDetailVo(dailyMealDetail));
        });
        return dailyMealDetailVoList;
    }

    @Override
    public DailyMealDetailVo getById(Integer id) {
        DailyMealDetail dailyMealDetail = dailyMealDetailMapper.selectById(id);
        if (dailyMealDetail != null){
            return getDailyMealDetailVo(dailyMealDetail);
        }
        return null;
    }

    @Override
    public boolean create(DailyMealDetailDto dailyMealDetailDto) {
        DailyMealDetail dailyMealDetail = dailyMealDetailStructMapper.dtoToEntity(dailyMealDetailDto);
        return dailyMealDetailMapper.insert(dailyMealDetail) > 0;
    }

    @Override
    public boolean update(DailyMealDetailDto dailyMealDetailDto) {
        DailyMealDetail dailyMealDetail = dailyMealDetailStructMapper.dtoToEntity(dailyMealDetailDto);
        return dailyMealDetailMapper.updateById(dailyMealDetail) > 0;
    }

    @Override
    public boolean remove(Integer id) {
        return dailyMealDetailMapper.deleteById(id) > 0;
    }

    private DailyMealDetailVo getDailyMealDetailVo(DailyMealDetail dailyMealDetail) {

        DailyMealDetailVo dailyMealDetailVo = dailyMealDetailStructMapper.entityToVo(dailyMealDetail);

        dailyMealDetailVo.setIngredient(ingredientService.getById(dailyMealDetailVo.getIngredientId()));

        return dailyMealDetailVo;
    }

}
