package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

public interface ProductGroupInfoService {

	// 기획전 등록
	public int insertProductGroup(ProductGroupInfoVo productGroupInfoVo) throws Exception;
	
	// 기획전 목록
	public List<ProductGroupInfoVo> selectProductGroupList() throws Exception;
	
	// 기획전 1건
	public ProductGroupInfoVo selectProductGroup(int prdgrIdx) throws Exception;
}
