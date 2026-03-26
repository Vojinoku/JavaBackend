package com.vojin.presentation2.security;

import com.vojin.presentation2.exception.BadRequestException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.util.Date;


@Component
public class JwtTokenProvider {

    @Value("${app.jwt-expiration}")
    private Long expDate;

    @Value("${app.jwt-secret}")
    private String jwtSecret;

    @Value("${app.refresh-expiration}")
    private Long refreshExpDate;


    public String generateToken(Authentication authentication){
        String username = authentication.getName();
        Date  now = new Date();
        Date expirationDate = new Date(now.getTime() + expDate);
        return Jwts.builder().subject(username).issuedAt(now).expiration(expirationDate).signWith(key()).compact();
    }

    public String generateRefreshToken(Authentication authentication){
        String username = authentication.getName();
        Date  now = new Date();
        Date expirationDate = new Date(now.getTime() + refreshExpDate);
        return Jwts.builder().subject(username).issuedAt(now).expiration(expirationDate).signWith(key()).compact();
    }


    private SecretKey key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    public boolean validateToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(key())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            return !claims.getExpiration().before(new Date());
        } catch (ExpiredJwtException e) {
            throw  new BadRequestException("Token is expired!!!");
        } catch (SignatureException e) {
            throw  new BadRequestException("Bad Token Signature!!!");
        }
    }

    public String getUsernameFromToken(String token){
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload().getSubject();
    }


}
