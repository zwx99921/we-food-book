package com.we.foodbook.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * @author we
 * @version 1.0
 * @date 2026-04-07
 * @description 查询参数 实体类
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryParams {

    @Default
    @Min(value = 1, message = "当前页码最小为1")
    private Integer current = 1;

    @Default
    @Min(value = 1, message = "每页数量最小为1")
    @Max(value = 100, message = "每页数量最大为100")
    private Integer size = 10;

    @Size(max = 50, message = "关键词长度不能超过50")
    @Pattern(regexp = "^[a-zA-Z0-9\\u4e00-\\u9fa5]*$", message = "关键词只能包含中英文和数字")
    private String keyword;

    private Integer status = null;

}
