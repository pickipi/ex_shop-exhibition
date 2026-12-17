package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

@Mapper
public interface ProductGroupInfoMapper {
	
	// 기획전 등록
	public int insertProductGroup(ProductGroupInfoVo productGroupInfoVo) throws Exception;
	
	// 기획전 목록 (최근 등록순)
	public List<ProductGroupInfoVo> selectProductGroupList() throws Exception;
	
	// 기획전 1건
	public ProductGroupInfoVo selectProductGroup(int prdgrIdx) throws Exception;

}
