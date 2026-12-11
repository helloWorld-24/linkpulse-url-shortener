package com.example.demo.service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.contriller.ShortUrl;
import com.example.demo.model.CreateShortUrlCmd;
import com.example.demo.model.ShortUrlDto;
import com.example.demo.property.ApplicationProperty;
import com.example.demo.repository.ShortUrlRepository;

@Service
@Transactional(readOnly = true)
public class ShortUrlService {
   
	private final ShortUrlRepository shortUrlRepository;
    private final EntityMapper entityMapper;
    private final ApplicationProperty property;
    private final UrlExistenceValidator urlExistenceValidator;

	public ShortUrlService(ShortUrlRepository shortUrlRepository, EntityMapper entityMapper,
			ApplicationProperty property, UrlExistenceValidator urlExistenceValidator) {
		super();
		this.shortUrlRepository = shortUrlRepository;
		this.entityMapper = entityMapper;
		this.property = property;
		this.urlExistenceValidator = urlExistenceValidator;
	}


	public List<ShortUrlDto> findAllPublicShortUrls()
	{
		return shortUrlRepository.findPublicShortUrls()
				.stream().map(entityMapper::toShortUrlDto).toList();
	}
	
	@Transactional
	public ShortUrlDto createShortUrl(CreateShortUrlCmd cmd)
	{
		if(property.validateOriginalUrl())
		{
			boolean urlExists=urlExistenceValidator.isUrlExists(cmd.originalUrl());
			if(!urlExists)//.startsWith("http")
			{
				throw new RuntimeException("invalid URL"+cmd.originalUrl());
			}
		}
		var shortKey=generateUniqueShortKey();
		var shortUrl=new ShortUrl();
		shortUrl.setOriginalUrl(cmd.originalUrl());
		shortUrl.setShortKey(shortKey);
		shortUrl.setCreatedBy(null);
		shortUrl.setIsPrivate(false);
		shortUrl.setClickCount(0L);
		shortUrl.setExpiresAt(Instant.now().plus(property.defaultExpryInDays(),java.time.temporal.ChronoUnit.DAYS));
		shortUrl.setCreatedAt(Instant.now());
		shortUrlRepository.save(shortUrl);
		return entityMapper.toShortUrlDto(shortUrl);
	}
	
	private String generateUniqueShortKey()
	{ 
		String shortKey;
		do {
			shortKey=generateRandomShortKey();
		}while(shortUrlRepository.existsByShortKey(shortKey));
	 	return shortKey;
	}
	
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final int SHORT_KEY_LENGTH = 6;
	private static final SecureRandom RANDOM = new SecureRandom();

	public static String generateRandomShortKey() {
	    return RANDOM.ints(SHORT_KEY_LENGTH, 0, CHARACTERS.length())
	            .mapToObj(CHARACTERS::charAt)
	            .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
	            .toString();
	}
	
	 @Transactional
	    public Optional<ShortUrlDto> accessShortUrl(String shortKey, Long userId) {
	        Optional<ShortUrl> shortUrlOptional = shortUrlRepository.findByShortKey(shortKey);
	        if(shortUrlOptional.isEmpty()) {
	            return Optional.empty();
	        }
	        ShortUrl shortUrl = shortUrlOptional.get();
	        if(shortUrl.getExpiresAt() != null && shortUrl.getExpiresAt().isBefore(Instant.now())) {
	            return Optional.empty();
	        }
	        if(shortUrl.getIsPrivate() != null && shortUrl.getCreatedBy() != null
	                && !Objects.equals(shortUrl.getCreatedBy().getId(), userId)) {
	            return Optional.empty();
	        }
	        shortUrl.setClickCount(shortUrl.getClickCount()+1);
	        shortUrlRepository.save(shortUrl);
	        return shortUrlOptional.map(entityMapper::toShortUrlDto);
	    }
}
