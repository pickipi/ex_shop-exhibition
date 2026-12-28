package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ProductGroupProductVo;

public interface ProductGroupProductService {

	public List<ProductGroupProductVo> selectGroupProducts(int prdgrIdx) throws Exception;
	
	public int insertGroupProducts(int prdgrIdx, List<Integer> prdIdxList) throws Exception;
	
	public int updateGroupProductViews(int prdgrIdx, List<Integer> viewIdxList) throws Exception;
	
	public int deleteGroupProducts(int prdgrIdx, List<Integer> prdgrPrdIdxList)throws Exception;
}
