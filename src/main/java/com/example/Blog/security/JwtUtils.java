package com.example.Blog.security;

import io.jsonwebtoken.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Date;

public class JwtUtils {

    private static final String SECRET_KEY = "BuCokGizliVeUzunBirTestAnahtaridirLutfenGercekteKullanmayinJWTGuvenlikAnahtariDikkatEdinLutfen";
    private static final long EXPIRATION_MS = 86400000; // 24 saat

    public static String generateToken(Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + EXPIRATION_MS))
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }

    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + EXPIRATION_MS))
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }


    public static String getUsernameFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Token doğrulama metodu eklendi
    public static boolean validateToken(String authToken) {
        try {
            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(authToken);
            return true;
        } catch (SignatureException e) {
            System.err.println("Geçersiz JWT imzası: " + e.getMessage());
        } catch (MalformedJwtException e) {
            System.err.println("Biçimi bozuk JWT: " + e.getMessage());
        } catch (ExpiredJwtException e) {
            System.err.println("JWT süresi doldu: " + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.err.println("Desteklenmeyen JWT: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("JWT String'i boş: " + e.getMessage());
        }
        return false;
    }
}