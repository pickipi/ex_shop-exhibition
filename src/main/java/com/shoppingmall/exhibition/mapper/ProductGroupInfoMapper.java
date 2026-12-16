package com.shoppingmall.exhibition.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

@Mapper
public interface ProductGroupInfoMapper {
	
	// 기획전 등록
	public int insertProductGroup(ProductGroupInfoVo productGroupInfoVo) throws Exception;

}
