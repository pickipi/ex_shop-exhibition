package com.shoppingmall.exhibition.service;

import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

public interface ProductGroupInfoService {

	// 기획전 등록
	public int insertProductGroup(ProductGroupInfoVo productGroupInfoVo) throws Exception;
}
