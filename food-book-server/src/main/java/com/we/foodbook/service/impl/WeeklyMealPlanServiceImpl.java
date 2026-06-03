package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.WeeklyMealPlanMapper;
import com.we.foodbook.mapstruct.WeeklyMealPlanStructMapper;
import com.we.foodbook.model.dto.WeeklyMealPlanDto;
import com.we.foodbook.model.po.WeeklyMealPlan;
import com.we.foodbook.model.vo.WeeklyMealPlanVo;
import com.we.foodbook.service.WeeklyMealPlanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 一周食材规划表（主表） 服务实现类
 */

@Slf4j
@Service
public class WeeklyMealPlanServiceImpl extends ServiceImpl<WeeklyMealPlanMapper, WeeklyMealPlan> implements WeeklyMealPlanService {


    @Autowired
    private WeeklyMealPlanMapper weeklyMealPlanMapper;

    @Autowired
    private WeeklyMealPlanStructMapper weeklyMealPlanStructMapper;

    @Override
    public PageResult<WeeklyMealPlanVo> pageList(QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();
        Integer status = queryParams.getStatus();

        Page<WeeklyMealPlan> page = new Page<>(current, size);
        LambdaQueryWrapper<WeeklyMealPlan> queryWrapper = new LambdaQueryWrapper<>();

        if (status != null) {
            queryWrapper.eq(WeeklyMealPlan::getStatus, status);
        }

        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like(WeeklyMealPlan::getTitle, keyword);
        }

        Page<WeeklyMealPlan> weeklyMealPlanPage = weeklyMealPlanMapper.selectPage(page, queryWrapper);

        List<WeeklyMealPlanVo> weeklyMealPlanVoList = weeklyMealPlanStructMapper.entityToVoList(weeklyMealPlanPage.getRecords());

        return new PageResult<>(weeklyMealPlanPage.getTotal(), weeklyMealPlanPage.getCurrent(), weeklyMealPlanPage.getSize(), weeklyMealPlanPage.getPages(), weeklyMealPlanVoList);
    }

    @Override
    public WeeklyMealPlanVo getById(Integer weeklyMealPlanId) {
        WeeklyMealPlan weeklyMealPlan = weeklyMealPlanMapper.selectById(weeklyMealPlanId);
        if (weeklyMealPlan != null) {
            return weeklyMealPlanStructMapper.entityToVo(weeklyMealPlan);
        }
        return null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean create(WeeklyMealPlanDto dto) {
        WeeklyMealPlan weeklyMealPlan = weeklyMealPlanStructMapper.dtoToEntity(dto);
        return weeklyMealPlanMapper.insert(weeklyMealPlan) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(WeeklyMealPlanDto dto) {
        if (dto.getId() == null) {
            log.warn("更新周食计划失败: ID为空");
            return false;
        }

        WeeklyMealPlan existPlan = weeklyMealPlanMapper.selectById(dto.getId());
        if (existPlan == null) {
            log.warn("更新周食计划失败: 记录不存在");
            return false;
        }
        WeeklyMealPlan weeklyMealPlan = weeklyMealPlanStructMapper.dtoToEntity(dto);
        return weeklyMealPlanMapper.updateById(weeklyMealPlan) > 0;
    }

    @Override
    public boolean remove(Integer id) {
        if (id == null) {
            log.warn("删除周食计划失败: ID为空");
            return false;
        }

        WeeklyMealPlan existPlan = weeklyMealPlanMapper.selectById(id);
        if (existPlan == null) {
            log.warn("删除周食计划失败: 记录不存在");
            return false;
        }

        return weeklyMealPlanMapper.deleteById(id) > 0;
    }

    @Override
    public List<WeeklyMealPlanVo> showList() {
        LambdaQueryWrapper<WeeklyMealPlan> queryWrapper = new LambdaQueryWrapper<>();
        LocalDate today = LocalDate.now();
        queryWrapper
                .le(WeeklyMealPlan::getStartDate, today)
                .ge(WeeklyMealPlan::getEndDate, today)
                .eq(WeeklyMealPlan::getStatus, 1)
                .orderByDesc(WeeklyMealPlan::getCreateTime)
                .last("limit 2");
        List<WeeklyMealPlan> weeklyMealPlanList = weeklyMealPlanMapper.selectList(null);
        if (weeklyMealPlanList != null && !weeklyMealPlanList.isEmpty()) {
            return weeklyMealPlanStructMapper.entityToVoList(weeklyMealPlanList);
        }
        return Collections.emptyList();
    }


}
