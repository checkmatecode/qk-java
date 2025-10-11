package com.qk.management.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;

/**
 * @author 李智勇
 * @data 2025/10/11 9:51
 */

public class JwtTests {
    //生成令牌
    @Test
    public void testBuildToken() {
        String jwt = Jwts.builder()
                .setSubject("zhangsan")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(SignatureAlgorithm.HS512, "qk123")
                .compact();
        System.out.println(jwt);
    }
    //解析令牌
    @Test
    public void testParseToken() {
        String jwt = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ6aGFuZ3NhbiIsImlhdCI6MTc2MDE0ODAwNCwiZXhwIjoxNzYwMjM0NDA0fQ.ax2ffa9faDP5ytxegcpDbd2DqhWHklZpzSjR0aunhGy2l79XwxqFWt7g6tt6o9FeWUwqHagaRD1J8ruCJ-aJ4w";
    //解析令牌jwt
        Claims claims = Jwts.parser()
                .setSigningKey("qk123")
                .parseClaimsJws(jwt)
                .getBody();
                System.out.println(claims.getSubject());
    }

}
