package com.shoppingmall.exhibition.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

@Mapper
public interface ProductPatternInfoMapper {
	
	// 패턴 등록
	public int insertProductPattern(ProductPatternInfoVo productPatternInfoVo) throws Exception;

}
