package com.photography.platform.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expirationMs}")
    private int jwtExpirationMs;

    /**
     * 生成JWT令牌
     * @param usernameOrEmail 用户名或邮箱
     * @param userId 用户ID
     * @param role 用户角色
     * @return JWT令牌
     */
    public String generateJwtToken(String usernameOrEmail, Long userId, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("role", role);
        
        return Jwts.builder()
            .setClaims(claims)
            .setSubject(usernameOrEmail)
            .setIssuedAt(new Date())
            .setExpiration(new Date((new Date()).getTime() + jwtExpirationMs))
            .signWith(SignatureAlgorithm.HS512, jwtSecret)
            .compact();
    }

    /**
     * 从JWT令牌中获取用户名或邮箱
     * @param token JWT令牌
     * @return 用户名或邮箱
     */
    public String getUsernameOrEmailFromJwtToken(String token) {
        return Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token)
            .getBody().getSubject();
    }
    
    /**
     * 保持向后兼容的方法
     * @deprecated 建议使用getUsernameOrEmailFromJwtToken
     */
    @Deprecated
    public String getUserNameFromJwtToken(String token) {
        return getUsernameOrEmailFromJwtToken(token);
    }
    
    /**
     * 验证JWT令牌
     * @param authToken JWT令牌
     * @return 是否有效
     */
    public boolean validateJwtToken(String authToken) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(authToken);
            return true;
        } catch (Exception e) {
            // 记录异常但不抛出，保持过滤器的静默失败特性
            return false;
        }
    }

    public Long getUserIdFromJwtToken(String token) {
        Claims claims = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token)
            .getBody();
        return claims.get("userId", Long.class);
    }

    public String getRoleFromJwtToken(String token) {
        Claims claims = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token)
            .getBody();
        return claims.get("role", String.class);
    }


}