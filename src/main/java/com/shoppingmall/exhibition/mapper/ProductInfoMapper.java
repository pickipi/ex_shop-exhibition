package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.shoppingmall.exhibition.vo.ProductInfoVo;

@Mapper
public interface ProductInfoMapper {
	
	// 상품등록 정보 조회
	public List<ProductInfoVo> selectProductInfo() throws Exception; 

}
