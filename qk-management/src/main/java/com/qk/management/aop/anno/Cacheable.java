package com.qk.management.aop.anno;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;
/**
 * @author 李智勇
 * @data 2025/10/18 10:00
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Cacheable {

    String Key() default "";

    String keyPrefix() default "";

    long expireTime() default 0;

    TimeUnit expireTimeUnit() default TimeUnit.SECONDS;
}