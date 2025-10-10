package com.qk.common.exception;

import com.qk.common.enums.Code;

/**
 * @author 李智勇
 * @data 2025/10/10 19:42
 */

public class CommonException extends BaseException{
    public CommonException(Code code) {
        super(code.getMsg());
    }

    public static void throwCommonException(Code code) {
        throw new CommonException(code);
    }
}
