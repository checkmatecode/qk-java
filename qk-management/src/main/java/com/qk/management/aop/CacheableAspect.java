package com.qk.management.aop;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.qk.common.enums.ParamEnum;
import com.qk.common.exception.CommonException;
import com.qk.management.aop.anno.Cacheable;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/**
 * @author 李智勇
 * @data 2025/10/17 11:57
 */
@Slf4j
@Aspect
@Component
@SuppressWarnings("all")
public class CacheableAspect {

    @Autowired
    private StringRedisTemplate redisClient;
    @Pointcut("@annotation(com.qk.management.aop.anno.Cacheable)")
    public void pt() {
    }
    @Around("pt()")
    public Object cacheable(ProceedingJoinPoint pjp) throws NoSuchMethodException {
        Object returnValue = null;
        String key = null;
        long expireTime = 0L;
        TimeUnit expireTimeUnit = null;
        try {
            Class<?> targetClass = pjp.getTarget().getClass();
            String name = pjp.getSignature().getName();
            Method method = targetClass.getMethod(name);
            Cacheable annotation = method.getAnnotation(Cacheable.class);
            key = annotation.keyPrefix() + name;
            expireTime = annotation.expireTime();
            expireTimeUnit = annotation.expireTimeUnit();
            String jsonStr = redisClient.opsForValue().get(key);
            if (ObjectUtil.isNotEmpty(jsonStr)) {
                return JSONUtil.toBean(jsonStr, method.getReturnType());
            }
        } catch (Exception e) {
            log.error("缓存异常:{}", e.getMessage());
        }
        try {
            returnValue = pjp.proceed();
        } catch (Throwable e) {
            log.error("查询数据库异常:{}", e.getMessage());
            CommonException.throwCommonException(ParamEnum.OPERATE_ERROR);
        }
        try {
            redisClient.opsForValue().set(key, JSONUtil.toJsonStr(returnValue), expireTime, expireTimeUnit);
        } catch (Exception e) {
            log.error("缓存异常:{}", e.getMessage());
        }
        return returnValue;
    }
}
