package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.contriller.ShortUrl;
import com.example.demo.contriller.User;
import com.example.demo.model.ShortUrlDto;
import com.example.demo.model.UserDto;

@Service
public class EntityMapper {
  
	public ShortUrlDto toShortUrlDto(ShortUrl shortUrl)
	{
		UserDto userDto=null;
		if(shortUrl.getCreatedBy()!=null)
		{
			userDto = toUserDto(shortUrl.getCreatedBy());
		}
		
		return new ShortUrlDto(
                shortUrl.getId(),
                shortUrl.getShortKey(),
                shortUrl.getOriginalUrl(),
                shortUrl.getIsPrivate(),
                shortUrl.getExpiresAt(),
                userDto,
                shortUrl.getClickCount(),
                shortUrl.getCreatedAt()
        );
	}
	
	public UserDto toUserDto(User user) {
        return new UserDto(user.getId(), user.getName());
    }
}

