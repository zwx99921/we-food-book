package com.we.foodbook.controller;

import com.google.code.kaptcha.Producer;
import com.we.foodbook.common.R;
import com.we.foodbook.service.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-10
 * @description TODO
 */

@Api(tags = "前台")
@Slf4j
@RestController
@RequestMapping("/front")
public class FrontController {

    @Autowired
    private Producer kaptchaProducer;

    @Autowired
    private CarouselService carouselService;

    @Autowired
    private SystemNoticeService systemNoticeService;

    @Autowired
    private TopicCircleService topicCircleService;

    @Autowired
    private IngredientService ingredientService;

    @Autowired
    private WeeklyMealPlanService weeklyMealPlanService;

    @Autowired
    private ForumPostService forumPostService;

    @Autowired
    private ThemeCollectionService themeCollectionService;

    @ApiOperation("首页")
    @GetMapping("/index")
    public R index() {
        // 查询首页需要用到的信息：轮播图，系统消息，推荐帖子，帖子列表，用户信息，话题圈，食谱
        return R.ok();
    }

    @ApiOperation("获取验证码")
    @GetMapping("/getCaptcha")
    public void getCaptcha(@RequestParam String captchaId, HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 设置响应头
        response.setDateHeader("Expires", 0);
        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        response.addHeader("Cache-Control", "post-check=0, pre-check=0");
        response.setHeader("Pragma", "no-cache");
        response.setContentType("image/jpeg");

        // 生成验证码文本
        String captchaText = kaptchaProducer.createText();

        // 生成验证码图片
        BufferedImage captchaImage = kaptchaProducer.createImage(captchaText);

        // 存储到 Session（关键修改）
        HttpSession session = request.getSession();
        session.setAttribute(captchaId, captchaText);
        session.setMaxInactiveInterval(300); // 5分钟过期

        // 输出图片
        ServletOutputStream out = response.getOutputStream();
        ImageIO.write(captchaImage, "jpg", out);
        out.flush();
        out.close();
    }

    @ApiOperation("页面获取轮播图列表")
    @GetMapping("/getCarouselList")
    public R getCarouselList() {
        try {
            return R.ok().data("list", carouselService.showList());
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }

    @ApiOperation("页面系统消息")
    @GetMapping("/getSystemNoticeList")
    public R getSystemNoticeList() {
        try {
            return R.ok().data("list", systemNoticeService.showList());
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }

    @ApiOperation("页面话题圈列表")
    @GetMapping("/getTopicCircleList")
    public R getTopicCircleList() {
        try {
            return R.ok().data("list", topicCircleService.showList(0,0,5));
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }

    @ApiOperation("页面获取食材列表")
    @GetMapping("/getIngredientList")
    public R getIngredientList() {
        try {
            return R.ok().data("list", ingredientService.showList());
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }

    @ApiOperation("页面获取每周食谱列表")
    @GetMapping("/getWeeklyMealPlanList")
    public R getWeeklyMealPlanList() {
        try {
            return R.ok().data("list", weeklyMealPlanService.showList());
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }

    @ApiOperation("帖子列表")
    @GetMapping("/getForumPostList")
    public R getForumPostList() {
        try {
            return R.ok().data("list", forumPostService.showList());
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }

    @ApiOperation("作品征集信息")
    @GetMapping("/getThemeCollectionList")
    public R getThemeCollectionList() {
        try {
            return R.ok().data("list", themeCollectionService.showList());
        } catch (Exception e) {
            log.error("页面获取失败: {}", e.getMessage());
            return R.error().message("页面获取失败");
        }
    }


}
