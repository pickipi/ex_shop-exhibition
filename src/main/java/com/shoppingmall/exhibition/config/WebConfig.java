package com.shoppingmall.exhibition.config;

import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{
	@Value("${file.upload-dir}") // application.yml 값 (./uploads) 주입
	private String uploadDir;
	
	// 브라우저의 /uploads/** 요청을 실제 이미지가 담긴 디렉토리와 연결
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		String location = Path.of(uploadDir).toAbsolutePath().normalize().toUri().toString();
		
		if(!location.endsWith("/")) location += "/";
		
		registry.addResourceHandler("/uploads/**") // 이 URL로 요청이 왔을때 (이미지 저장 경로 내부 파일들)
				.addResourceLocations(location); // 실제 폴더에서 찾기
	}
}
