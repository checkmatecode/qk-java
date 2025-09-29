package com.qk.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 李智勇
 * @data 2025/9/29 9:25
 */
@Data
public class Result implements Serializable {
    private Integer code;
    private String msg;
    private Object data;

    private Result(){}
    public static Result success() {
        Result result = new Result();
        result.code = 1;
        result.msg = "success";
        return result;
    }

    public static Result success(Object object) {
        Result result = new Result();
        result.data = object;
        result.code = 1;
        result.msg = "success";
        return result;
    }

    public static Result error(String msg) {
        Result result = new Result();
        result.msg = msg;
        result.code = 0;
        return result;
    }

}
