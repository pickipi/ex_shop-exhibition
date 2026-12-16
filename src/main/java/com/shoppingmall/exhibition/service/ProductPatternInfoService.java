package com.shoppingmall.exhibition.service;

import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

public interface ProductPatternInfoService {
	
	// 패턴 등록
	public int insertProductPattern(ProductPatternInfoVo productPatternInfoVo, ProductGroupInfoVo productGroupInfoVo) throws Exception;

}
