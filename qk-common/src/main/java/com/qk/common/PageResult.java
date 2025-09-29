package com.qk.common;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author 李智勇
 * @data 2025/9/29 19:30
 */
@Data
@Builder
public class PageResult<T> {
    private Integer total;
    private List<T> rows;
}
