package org.example.libraryjwtapplication.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JWTservice {
        private final String SECRET_KEY = "mysecretkeymysecretkeymysecretkeymysecretkey";

        public String generateToken(String username){
            return Jwts.builder()
                    .subject(username)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis()
                            + 1000 * 60 * 60))
                    .signWith(Keys.hmacShaKeyFor(
                                    SECRET_KEY.getBytes()),
                            Jwts.SIG.HS256)
                    .compact();
        }
}
