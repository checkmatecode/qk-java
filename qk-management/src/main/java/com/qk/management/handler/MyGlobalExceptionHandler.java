package com.qk.management.handler;

import com.qk.common.Result;
import com.qk.common.constant.ResultError;
import com.qk.common.exception.CommonException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author 李智勇
 * @data 2025/10/7 9:40
 */
@Slf4j
@RestControllerAdvice
public class MyGlobalExceptionHandler {
    //处理异常
    //@ExceptionHandler(value = Exception.class)
    public Result handleException(Exception e){//方法形参中指定能够处理的异常类型
        log.error("服务器发生异常:{}", e.getMessage());
        //捕获到异常之后，响应一个标准的Result
        return Result.error(ResultError.OPERATE_FAILED);
    }
    //@ExceptionHandler(value = CommonException.class)
    public Result handleCommonException(CommonException e) {
        return Result.error(e.getMessage());
    }
}
