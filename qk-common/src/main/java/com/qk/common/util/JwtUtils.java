package com.qk.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * @author 李智勇
 * @data 2025/10/11 10:41
 */

public class JwtUtils {
    // 令牌过期时间12小时
    private static final long EXPIRE_TIME = 12 * 60 * 60 * 1000;
    // 密钥
    private static final String SECRET_KEY = "checkmate";

    /**
     * 生成令牌
     *
     * @param claims 令牌中携带自定义数据
     * @return String  JWT令牌
     */
    public static String generateToken(Map<String, Object> claims) {

        return Jwts.builder()
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    /**
     * 解析令牌
     *
     * @param token JWT令牌
     * @return Claims  令牌中携带自定义数据
     * <p>
     * 如果这个方法抛出任何异常就说明解析失败令牌无效！
     */
    public static Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}
