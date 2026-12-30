package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ExhibitionPatternVo;
import com.shoppingmall.exhibition.vo.ExhibitionProductVo;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

public interface ExhibitionDetailService {
	ProductGroupInfoVo selectExhibitionDetail(int prdgrIdx);

	List<ExhibitionPatternVo> selectExhibitionPatterns(int prdgrIdx);

	List<ExhibitionProductVo> selectExhibitionProducts(int prdgrIdx, String category, int page, int size, String sale);

	int countExhibitionProducts(int prdgrIdx, String category);

	List<String> selectCategories(int prdgrIdx);
}
