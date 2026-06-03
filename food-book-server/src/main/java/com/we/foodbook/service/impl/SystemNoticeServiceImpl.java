package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.SystemNoticeMapper;
import com.we.foodbook.mapstruct.SystemNoticeStructMapper;
import com.we.foodbook.model.dto.SystemNoticeDto;
import com.we.foodbook.model.po.SystemNotice;
import com.we.foodbook.model.vo.SystemNoticeVo;
import com.we.foodbook.service.SystemNoticeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Collections;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 系统公告表 服务实现类
 */

@Slf4j
@Service
public class SystemNoticeServiceImpl extends ServiceImpl<SystemNoticeMapper, SystemNotice> implements SystemNoticeService {

    @Autowired
    private SystemNoticeMapper systemNoticeMapper;

    @Autowired
    private SystemNoticeStructMapper systemNoticeStructMapper;

    @Override
    public PageResult<SystemNoticeVo> pageList(QueryParams queryParams) {

        int current = queryParams.getCurrent();
        int size = queryParams.getSize();
        String keyword = queryParams.getKeyword();

        Page<SystemNotice> page = new Page<>(current,size);

        LambdaQueryWrapper<SystemNotice> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText( keyword)) {
            queryWrapper.like(SystemNotice::getTitle,keyword);
        }

        Page<SystemNotice> systemNoticePage = systemNoticeMapper.selectPage(page, queryWrapper);

        List<SystemNoticeVo> systemNoticeVoList = systemNoticeStructMapper.entityToVoList(systemNoticePage.getRecords());

        PageResult<SystemNoticeVo> pageResult = new PageResult<>();
        pageResult.setTotal(systemNoticePage.getTotal());
        pageResult.setCurrent(systemNoticePage.getCurrent());
        pageResult.setPages(systemNoticePage.getPages());
        pageResult.setRecords(systemNoticeVoList);

        return pageResult;
    }

    @Override
    public SystemNoticeVo getById(Integer systemNoticeId) {
        QueryWrapper<SystemNotice> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", systemNoticeId);
        SystemNotice systemNotice = systemNoticeMapper.selectOne(queryWrapper);
        if (systemNotice != null) {
            return systemNoticeStructMapper.entityToVo(systemNotice);
        }
        return null;
    }

    @Override
    public boolean save(SystemNoticeDto systemNoticeDto) {
        SystemNotice systemNotice = systemNoticeStructMapper.dtoToEntity(systemNoticeDto);
        return systemNoticeMapper.insert(systemNotice) > 0;
    }

    @Override
    public boolean update(SystemNoticeDto systemNoticeDto) {
        SystemNotice systemNotice = systemNoticeStructMapper.dtoToEntity(systemNoticeDto);
        return systemNoticeMapper.updateById(systemNotice) > 0;
    }

    @Override
    public boolean remove(Integer systemNoticeId) {
        return systemNoticeMapper.deleteById(systemNoticeId) > 0;
    }

    @Override
    public List<SystemNoticeVo> showList() {
        LambdaQueryWrapper<SystemNotice> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(SystemNotice::getStatus,1)
                .orderByDesc(SystemNotice::getCreateTime)
                .last("limit 5");
        List<SystemNotice> systemNoticeList = systemNoticeMapper.selectList(queryWrapper);
        if (systemNoticeList != null && !systemNoticeList.isEmpty()) {
            return systemNoticeStructMapper.entityToVoList(systemNoticeList);
        }
        return Collections.emptyList();
    }
}
