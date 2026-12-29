package com.shoppingmall.exhibition.service;

import org.springframework.web.multipart.MultipartFile;

public interface ImageStorageService {
	// 이미지 저장 후 DB에 넣을 웹 경로 반환
	String store(MultipartFile file) throws Exception;
}
