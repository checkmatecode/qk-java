package com.qk.management.log;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 李智勇
 * @data 2025/10/2 16:13
 */

@Slf4j
public class LogTests2 {

    public static void main(String[] args) {
        log.info("info0000000000000000000000000000000");
        String msg1 ="我是错误";
        String msg2 ="我是错误3333333333";
        log.info("错误信息是：{}我爱你：{}",msg1,msg2);
    }

}
