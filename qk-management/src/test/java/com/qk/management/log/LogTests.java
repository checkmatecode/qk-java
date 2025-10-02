package com.qk.management.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author 李智勇
 * @data 2025/10/2 16:01
 */

public class LogTests {

    public static final Logger log = LoggerFactory.getLogger(LogTests.class);

    public static void main(String[] args) {

        log.info("info0000000000000000000000000000000");       // 记录普通信息
        log.debug("debug00000000000000000000000000000");    // 记录调试信息
        log.error("error000000000000000000000000000000");   // 记录错误信息
        log.warn("warn00000000000000000000000000000000");     // 记录警告信息
        log.trace("trace000000000000000000000000000000");   // 记录堆栈信息
        // log.fatal("fatal");  // 致命错误，虚拟机都来不及处理

    }

}