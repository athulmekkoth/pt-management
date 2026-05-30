package com.example.authservice.Util;


import org.springframework.beans.factory.annotation.Value;

import java.security.Key;

public class jwtUtil {

    private final Key secretKey;

    public jwtUtil(@Value("${jwt.secret}") String secret) {

        b


    }
}
