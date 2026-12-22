package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.shoppingmall.exhibition.vo.ProductGroupProductVo;

@Mapper
public interface ProductGroupProductMapper {

	// 오른쪽에 담은 상품과 할인가
	public List<ProductGroupProductVo> selectGroupProducts(int prdgrIdx) throws Exception;
	
	// 기획전에 상품 1개 담기 ( -> )
	public int insertGroupProduct(ProductGroupProductVo prdgrPrdVo) throws Exception;
	
	// 전시여부 수정(저장)
	public int updateGroupProductViews(@Param("prdgrIdx") int prdgrIdx,
									@Param("viewIdxList") List<Integer> viewIdxList) throws Exception;
	
	// 기획전에서 상품 여러개 빼기
	public int deleteGroupProducts(@Param("prdgrIdx") int prdgrIdx,
									@Param("prdgrPrdIdxList") List<Integer> prdgrPrdIdxList)throws Exception;
}
