package com.we.foodbook.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.model.dto.SystemNoticeDto;
import com.we.foodbook.model.po.SystemNotice;
import com.we.foodbook.model.vo.SystemNoticeVo;

import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-06
 * @description 系统公告表 服务类
 */

public interface SystemNoticeService extends IService<SystemNotice> {

    PageResult<SystemNoticeVo> pageList(QueryParams queryParams);

    SystemNoticeVo getById(Integer systemNoticeId);

    boolean save(SystemNoticeDto systemNoticeDto);

    boolean update(SystemNoticeDto systemNoticeDto);

    boolean remove(Integer systemNoticeId);

    List<SystemNoticeVo> showList();
}
