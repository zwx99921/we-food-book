package com.we.foodbook.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.we.foodbook.common.PageResult;
import com.we.foodbook.common.QueryParams;
import com.we.foodbook.mapper.BrowseHistoryMapper;
import com.we.foodbook.model.po.BrowseHistory;
import com.we.foodbook.model.vo.ForumPostVo;
import com.we.foodbook.service.BrowseHistoryService;
import com.we.foodbook.service.ForumPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-17
 * @description TODO
 */

@Service
public class BrowseHistoryServiceImpl extends ServiceImpl<BrowseHistoryMapper, BrowseHistory> implements BrowseHistoryService {

    @Autowired
    private BrowseHistoryMapper browseHistoryMapper;

    @Autowired
    private ForumPostService forumPostService;

    @Override
    public void add(Integer postId, Integer userId) {
        LambdaQueryWrapper<BrowseHistory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(BrowseHistory::getUserId, userId)
                .eq(BrowseHistory::getPostId, postId);
        BrowseHistory browseHistory = browseHistoryMapper.selectOne(queryWrapper);
        if (browseHistory != null) {
            browseHistoryMapper.deleteById(browseHistory);
        }
        browseHistory = new BrowseHistory();
        browseHistory.setUserId(userId);
        browseHistory.setPostId(postId);
        browseHistory.setBrowseDate(LocalDate.now());
        browseHistory.setCreateTime(new Date());
        save(browseHistory);
    }

    @Override
    public PageResult<ForumPostVo> listByUserId(Integer userId, QueryParams queryParams) {
        int current = queryParams.getCurrent();
        int size = queryParams.getSize();

        Page<BrowseHistory> page = new Page<>(current, size);
        LambdaQueryWrapper<BrowseHistory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(BrowseHistory::getUserId, userId).orderByDesc(BrowseHistory::getCreateTime);

        Page<BrowseHistory> browseHistoryPage = browseHistoryMapper.selectPage(page, queryWrapper);

        List<ForumPostVo> forumPostVoList = new ArrayList<>();
        browseHistoryPage.getRecords().forEach(browseHistory -> {
            ForumPostVo forumPostVo = forumPostService.getByIdAndStatus(browseHistory.getPostId(), 1);
            if (forumPostVo != null) {
                forumPostVoList.add(forumPostVo);
            }
        });

        PageResult<ForumPostVo> pageResult = new PageResult<>();
        pageResult.setCurrent(browseHistoryPage.getCurrent());
        pageResult.setSize(browseHistoryPage.getSize());
        pageResult.setTotal(browseHistoryPage.getTotal());
        pageResult.setRecords(forumPostVoList);
        return pageResult;
    }

    @Override
    public boolean removeByPostIdAndUserId(Integer postId, Integer userId) {
        LambdaQueryWrapper<BrowseHistory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(BrowseHistory::getUserId, userId)
                .eq(BrowseHistory::getPostId, postId);
        return browseHistoryMapper.delete(queryWrapper) > 0;
    }
}
