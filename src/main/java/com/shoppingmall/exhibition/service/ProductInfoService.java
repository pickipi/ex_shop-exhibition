package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ProductInfoVo;

public interface ProductInfoService {
	
	// 등록된 상품 조회
	public List<ProductInfoVo> selectAllProductInfo() throws Exception;
	
	// 상품 등록
	public int insertProduct(ProductInfoVo productInfoVo) throws Exception;

	// 기획전 브랜드 상품 중 아직 담지 않은 상품
	public List<ProductInfoVo> selectProductsForGroup(int prdgrIdx) throws Exception;
}
