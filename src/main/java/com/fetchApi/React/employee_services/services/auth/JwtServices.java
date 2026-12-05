package com.fetchApi.React.employee_services.services.auth;

import com.fetchApi.React.employee_services.entity.Role;
import com.fetchApi.React.employee_services.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class JwtServices {

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(UserEntity user, List<Role> roles){
        return Jwts.builder()
                .subject(String.valueOf(user.getId()))
                .claim("username",user.getUsername())
                .claim("email",user.getEmail())
                .claim("roles",roles)
                .signWith(getSecretKey())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+10*3600*1000L))
                .compact();
    }

    public Long getUserIdFromToken(String token)
    {
        Claims claims=Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return Long.valueOf(claims.getSubject());
    }

    public Set<String> getRolesFromToken(String token)
    {
        Claims claims=Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        System.out.println(claims);

        System.out.println(claims.get("roles", List.class).getClass().getName());

        List<String> roles=claims.get("roles",List.class);

        if(roles!=null)
        {
            return roles.stream().collect(Collectors.toSet());
        }

        return new HashSet<>();
    }
}
