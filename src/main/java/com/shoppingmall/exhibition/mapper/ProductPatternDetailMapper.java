package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;

@Mapper
public interface ProductPatternDetailMapper {
	// 패턴별 상세 패턴 목록
	public List<ProductPatternDetailVo> selectPtDetailList(int prdptIdx) throws Exception;
	
	// 상세 패턴 등록
	public int insertPtDetail(ProductPatternDetailVo ptDetailVo) throws Exception;
	
	// 상세 패턴 삭제
	public int deletePtDetails(@Param("prdptIdx") int prdptIdx,
		 						@Param("ptDetailIdxList") List<Integer> ptDetailIdxList) throws Exception;
	
	// 선택한 패턴의 상세 전부 삭제 (패턴 삭제 전 자식부터 제거 : FK 제약)
	public int deletePtDetailsByPatterns(@Param("prdgrIdx") int prdgrIdx,
										@Param("prdptIdxList") List<Integer> prdptIdxList) throws Exception;
}
