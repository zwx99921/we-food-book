package com.we.foodbook.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description 文件工具类
 */

@Slf4j
public class FileUtils {

    /**
     * 查看整个路径文件夹是否存在，不存在则创建
     */
    public static void makeDirs(String path) {
       File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    /**
      * 上传文件
      * @param file 文件
      * @param path 路径
      * @return 文件路径
      */
    public static String uploadFile(MultipartFile file,String path) {

        // 判断文件是否为空
        if (file == null) {
            throw new IllegalArgumentException("文件对象不能为空");
        }

        if (file.isEmpty()) {
            throw new IllegalArgumentException("上传的文件不能为空");
        }

        // 获取文件名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.trim().isEmpty()) {
            throw new IllegalArgumentException("文件名不能为空");
        }

        // 获取文件扩展名
        String extension = getFileExtension(originalFilename);
        if (!isValidFileExtension(extension)) {
            throw new IllegalArgumentException("文件格式不正确");
        }

        // 判断文件大小
        if (file.getSize() > 1024 * 1024 * 10) {
            throw new IllegalArgumentException("文件大小不能超过10MB");
        }

        // 生成文件名
        String filename = UUID.randomUUID().toString().replace("-", "") + System.currentTimeMillis() + "." + extension;

        // 访问文件的相对路径
        String url = PathUtils.join(path, filename);

        // 获取上传文件的绝对路径
        String uploadPath = PathUtils.join(PathUtils.getProjectPath(), url);

        // 创建文件夹
        makeDirs(uploadPath);

        try {
            file.transferTo(new File(uploadPath));
            return PathUtils.toURL(url);
        } catch (Exception e) {
            throw new RuntimeException("文件上传失败，请稍后重试", e);
        }
    }

    /**
      * 获取文件扩展名
      * @param filename 文件名
      * @return 文件扩展名
      */
    private static String getFileExtension(String filename) {
        int dotIndex = filename.lastIndexOf(".");
        if (dotIndex == -1) {
            return "";
        }
        return filename.substring(dotIndex + 1);
    }

    /**
      * 判断文件扩展名是否合法
      * @param extension 文件扩展名
      * @return 是否合法
      */
    private static boolean isValidFileExtension(String extension) {
        String[] validExtensions = {"jpg", "jpeg", "png", "gif"};
        for (String validExtension : validExtensions) {
            if (validExtension.equalsIgnoreCase(extension)) {
                return true;
            }
        }
        return false;
    }

}
