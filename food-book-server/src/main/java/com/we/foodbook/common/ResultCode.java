package com.we.foodbook.common;

/**
 * 定义返回结果的代码
 */
public interface ResultCode {
    // 成功
    Integer SUCCESS = 20000;

    // 错误
    Integer ERROR = 20001;

    // 未授权
    Integer UNAUTHORIZED = 50006;

    // 非法令牌
    Integer INVALID_TOKEN = 50008;

    // 其他客户端已登录
    Integer OTHER_CLIENT_LOGIN = 50012;

    // 令牌已过期
    Integer TOKEN_EXPIRED = 50014;
}
