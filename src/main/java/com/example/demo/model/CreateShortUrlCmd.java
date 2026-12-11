package com.example.demo.model;

public record CreateShortUrlCmd(String originalUrl,Boolean isPrivate,Integer expirationInDays,Long userId) {
    
}
