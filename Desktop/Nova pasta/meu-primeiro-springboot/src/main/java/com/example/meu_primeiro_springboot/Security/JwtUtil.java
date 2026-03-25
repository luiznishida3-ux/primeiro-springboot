package com.example.meu_primeiro_springboot.Security;
import com.example.meu_primeiro_springboot.model.Usuarios;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.security.Key;

import static io.jsonwebtoken.Jwts.builder;

public class JwtUtil {
    private static  final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static  final long EXPIRATION_TIME = 86400000;

    public static String generatedToken(String nome){
        String compact = builder().setSubject(nome).setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)).signWith(key, SignatureAlgorithm.HS256).compact();
        return compact;
    }
    public static String extractnome(String token){
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJwt(token).getBody().getSubject();
    }
    public static boolean validateToken(String token){
        try{
          Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJwt(token);
          return true;
        } catch (Exception e) {
            return false;
        }
    }
}
