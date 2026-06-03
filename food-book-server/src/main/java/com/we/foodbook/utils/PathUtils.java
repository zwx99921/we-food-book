package com.we.foodbook.utils;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-08
 * @description 路径工具类
 */
public class PathUtils {

    public static String getProjectPath() {
        return System.getProperty("user.dir");
    }

    /**
     * 拼接路径（推荐）
     */
    public static String join(String... paths) {
        if (paths == null || paths.length == 0) {
            return "";
        }
        Path result = Paths.get(paths[0]);
        for (int i = 1; i < paths.length; i++) {
            result = result.resolve(paths[i]);
        }
        return result.toString();
    }

    // 转URL
    public static String toURL(String path) {
        return path.replace("\\", "/");
    }

    /**
     * 安全拼接（自动处理分隔符）
     */
    public static String joinSafe(String parent, String child) {
        if (parent == null || parent.isEmpty()) {
            return child;
        }
        if (child == null || child.isEmpty()) {
            return parent;
        }
        String separator = File.separator;
        // 去除 parent 末尾的分隔符
        String normalizedParent = parent.endsWith(separator) ?
                parent.substring(0, parent.length() - 1) : parent;
        // 去除 child 开头的分隔符
        String normalizedChild = child.startsWith(separator) ?
                child.substring(1) : child;
        return normalizedParent + separator + normalizedChild;
    }

}
