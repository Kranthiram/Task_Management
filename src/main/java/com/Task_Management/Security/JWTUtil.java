package com.Task_Management.Security;

import java.security.Key;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.Task_Management.Entity.UserAuth;
import com.Task_Management.Enum.Permission;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

    private final Key key;

    private final long expireTime = 1000L * 60 * 60 * 12;

    public JWTUtil() {

        String secret = System.getenv("JWT_SECRET");

        if (secret == null || secret.isEmpty()) {
            secret = "Replace this place with some secret key";
        }

        key = Keys.hmacShaKeyFor(secret.getBytes());
    }


    public String generateToken(UserAuth user) {

        Set<Permission> permissions =
                RoleBasedPermission
                        .getRoleBasedPermission()
                        .getOrDefault(user.getRole(), Set.of());

        return Jwts.builder()
                .setSubject(user.getUserOfficialEmail())
                .claim("role", user.getRole().name())
                .claim(
                    "permission",
                    permissions.stream()
                            .map(Enum::name)
                            .collect(Collectors.toList())
                )
                .setIssuedAt(new Date())
                .setExpiration(
                    new Date(System.currentTimeMillis() + expireTime)
                )
                .signWith(
                    key,
                    SignatureAlgorithm.HS256
                )
                .compact();
    }


    public boolean validateToken(String token) {

        try {

            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);

            return true;

        } catch (JwtException | IllegalArgumentException e) {

            return false;
        }
    }


    public Claims getClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


    public String getUserEmail(String token) {

        return getClaims(token).getSubject();
    }


    public String extractToken(String header) {

        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }

        return null;
    }
}