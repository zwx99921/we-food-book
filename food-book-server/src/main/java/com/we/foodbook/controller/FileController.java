package com.we.foodbook.controller;

import com.we.foodbook.common.R;
import com.we.foodbook.config.FileUploadConfig;
import com.we.foodbook.utils.FileUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description 文件上传 前端控制器
 */

@Api(tags = "文件上传")
@Slf4j
@RestController
@RequestMapping("/upload")
public class FileController {

    @Autowired
    private FileUploadConfig fileUploadConfig;

    /**
     * 上传头像
     *
     * @param file 文件
     * @return 文件路径
     */
    @ApiOperation("上传头像")
    @PostMapping("/avatar")
    public R uploadAvatar(@RequestParam("file") MultipartFile file, @RequestParam(value = "type", required = true) String type) {
        if (!"admin".equals(type)) {
            String url = FileUtils.uploadFile(file, fileUploadConfig.getAvatarUser());
            return R.ok().message("上传成功").data("url", url);
        } else {
            String url = FileUtils.uploadFile(file, fileUploadConfig.getAvatarAdmin());
            return R.ok().message("上传成功").data("url", url);
        }
    }

    /**
     * 上传轮播图
     *
     * @param file 文件
     * @return 文件路径
     */
    @ApiOperation("上传轮播图")
    @PostMapping("/banner")
    public R uploadBanner(@RequestParam("file") MultipartFile file) {
        String url = FileUtils.uploadFile(file, fileUploadConfig.getBanner());
        return R.ok().message("上传成功").data("url", url);
    }

    /**
     * 上传食材图片
     *
     * @param file 文件
     * @return 文件路径
     */
    @ApiOperation("上传食材图片")
    @PostMapping("/ingredient")
    public R uploadIngredient(@RequestParam("file") MultipartFile file) {
        String url = FileUtils.uploadFile(file, fileUploadConfig.getIngredient());
        return R.ok().message("上传成功").data("url", url);
    }

    /**
     * 上传文章图片
     *
     * @param file 文件
     * @return 文件路径
     */
    @ApiOperation("上传文章图片")
    @PostMapping("/article")
    public R uploadArticle(@RequestParam("file") MultipartFile file) {
        String url = FileUtils.uploadFile(file, fileUploadConfig.getArticle());
        return R.ok().message("上传成功").data("url", url);
    }

    /**
     * 上传文件
     *
     * @param path 文件路径
     * @param file 文件
     * @return 文件路径
     */
    @ApiOperation("上传文件")
    @PostMapping("/{path}")
    public R uploadPath(@PathVariable String path, @RequestParam("file") MultipartFile file) {
        String url = FileUtils.uploadFile(file, fileUploadConfig.getPath() + path);
        return R.ok().message("上传成功").data("url", url);
    }


}
