package com.security.practica_seguridad.common.infrastructure.service;

import java.security.Key;
import java.util.Date;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import io.jsonwebtoken.SignatureException; 

@Service
@RequiredArgsConstructor
public class JwtService {
    
    private static final String SECRED_KEY = "a7F3kL9mN2pQ5rS8tU1vW4xY6zB0cE3gH5jK7nM9pR2sT5uV8wX1zC4eF6hI8";
    private static final long TOKEN_EXPIRATION  = 1000*60*60*24;

    public String generateToken(UserDetails userDetails){
        Map<String,Object> claims = Map.of("authorities",userDetails.getAuthorities()
                                    .stream()
                                    .map(GrantedAuthority::getAuthority)
                                    .toList()
                                );
        return generateToken(claims,userDetails.getUsername()); 
    }

    public String generateToken(Map<String,Object> claims, String subjet){
        return Jwts.builder()
                        .setClaims(claims)
                        .setSubject(subjet)
                        .setIssuedAt(new Date(System.currentTimeMillis()))
                        .setExpiration(new Date(System.currentTimeMillis()+TOKEN_EXPIRATION))
                        .signWith(getSigInKey(),SignatureAlgorithm.HS256)
                        .compact();
    }

    private Key getSigInKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRED_KEY);
        return Keys.hmacShaKeyFor(keyBytes);

    }

    //Para el filtro
    private Claims getAllClaims(String token){
        
        try{
            return Jwts
                    .parserBuilder()
                    .setSigningKey(getSigInKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

        }catch(ExpiredJwtException e){
            return e.getClaims();

        }catch(UnsupportedJwtException | MalformedJwtException | IllegalArgumentException | SignatureException e){
            throw new RuntimeException("invalid JWT token or mal formed " + e);
        }

    }

    public String getUsername(String token){
        return getAllClaims(token).getSubject();
    }


    
}
