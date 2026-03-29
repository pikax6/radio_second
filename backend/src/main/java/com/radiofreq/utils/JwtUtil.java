package com.radiofreq.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;

import java.util.Date;
import java.util.Map;

/*
* JWT工具类--用户登录生成JWT,与请求拦截解析JWT时使用
* */
public class JwtUtil {

    //JWT秘钥
    private static final String SECRET_KEY = "movies.jwt.secretKey";
    //JWT过期时间,两小时
    private static final Long EXPIRATION_TIME = 60*60*60*2L;

    /**
     * 生成jwt
     */
    public static String createJWT( Map<String, Long> claims) {
        return   JWT.create()
                .withPayload(claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .sign(Algorithm.HMAC256(SECRET_KEY));
    }

    /**
     * 解析Token
     */
    public static Map<String, Claim> parseJWT(String token) {
        return JWT.require(Algorithm.HMAC256(SECRET_KEY))
                .build()
                .verify(token).getClaims();
    }
}
