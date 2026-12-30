package com.shoppingmall.exhibition.service.impl;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.shoppingmall.exhibition.service.ImageStorageService;

@Service
public class ImageStorageServiceImpl implements ImageStorageService{
	
	private static final Logger logger = LoggerFactory.getLogger(ImageStorageServiceImpl.class);
	
	private static final Set<String> ALLOWED = Set.of("jpg", "jpeg", "png", "gif", "webp"); // 허용 확장자
	
	@Value("${file.upload-dir}")
	private String uploadDir;
	
	
	@Override
	public String store(MultipartFile file) throws Exception {
		
		if(file == null || file.isEmpty()) return null; // 파일이 선택되지 않음
		
		// 원본이름에서는 확장자만 사용하도록
		String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
		
		if(extension == null || !ALLOWED.contains(extension.toLowerCase())) { // 확장자 모두 소문자로 바꿔서도 존재하지 않거나 null이면
			throw new IllegalArgumentException("이미지 파일(jpg, jpeg, png, gif, webp)만 등록할 수 있습니다.");
		}
		
		Path dir = Path.of(uploadDir).toAbsolutePath().normalize();
		Files.createDirectories(dir); // 폴더가 없을 경우 생성
		
		String savedName = UUID.randomUUID() + "." + extension.toLowerCase(); // 겹치지 않도록 UUID를 활용해 저장될 새 이름 부여
		
		try(InputStream in = file.getInputStream()){
			Files.copy(in, dir.resolve(savedName));
		}
		
		return "/uploads/" + savedName; // DB에는 웹 경로만 저장
	}
}
