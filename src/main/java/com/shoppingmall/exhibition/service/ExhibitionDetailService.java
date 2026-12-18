package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ExhibitionPatternVo;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductInfoVo;

public interface ExhibitionDetailService {
	ProductGroupInfoVo selectExhibitionDetail(int prdgrIdx);

	List<ExhibitionPatternVo> selectExhibitionPatterns(int prdgrIdx);

	List<ProductInfoVo> selectExhibitionProducts(int prdgrIdx);
}
