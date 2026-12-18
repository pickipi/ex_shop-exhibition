package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

public interface ProductPatternInfoService {
	
	// 패턴 등록
	public int insertProductPattern(ProductPatternInfoVo productPatternInfoVo) throws Exception;
	
	// 기획전별 패턴 목록
	public List<ProductPatternInfoVo> selectPatternListByGroup(int prdgrIdx) throws Exception;

	// 패턴 삭제
	public int deleteProductPatterns(int prdgrIdx, List<Integer> prdptIdxList) throws Exception;
}
