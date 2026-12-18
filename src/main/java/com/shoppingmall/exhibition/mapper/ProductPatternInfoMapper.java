package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

@Mapper
public interface ProductPatternInfoMapper {
	
	// 패턴 등록
	public int insertProductPattern(ProductPatternInfoVo productPatternInfoVo) throws Exception;
	
	// 기획전별 패턴 목록 (패턴순서대로)
	public List<ProductPatternInfoVo> selectPatternListByGroup(int prdgrIdx) throws Exception;
	
	// 패턴 삭제
	public int deleteProductPatterns(@Param("prdgrIdx") int prdgrIdx,
			 						@Param("prdptIdxList") List<Integer> prdptIdxList) throws Exception;

}
