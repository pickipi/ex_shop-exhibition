package com.shoppingmall.exhibition.service;

import java.util.List;


import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;

public interface PtDetailService {
	// 패턴별 상세 패턴 목록
	public List<ProductPatternDetailVo> selectPtDetailList(int prdptIdx) throws Exception;
	
	// 상세 패턴 등록
	public int insertPtDetail(ProductPatternDetailVo ptDetailVo) throws Exception;
	
	// 상세 패턴 삭제
	public int deletePtDetails(int prdptIdx, List<Integer> ptDetailIdxList) throws Exception;
}
