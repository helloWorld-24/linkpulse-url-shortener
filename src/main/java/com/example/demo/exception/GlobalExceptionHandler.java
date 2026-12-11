package com.example.demo.exception;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    
	private static final Logger log=LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	@ExceptionHandler(ShortUrlNotFoundException.class)
	String handleShortUrlNotFoundException(ShortUrlNotFoundException ex)
	{
		log.error("short Url not found:{}",ex.getMessage());
		return "error/404";
	}
}
