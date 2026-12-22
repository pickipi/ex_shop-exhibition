package com.shoppingmall.exhibition.service;

import java.util.List;

import com.shoppingmall.exhibition.vo.ExhibitionListVo;

public interface ExhibitionListService {

	List<ExhibitionListVo> selectExhibitionList(String brand, String theme, int page, int size);

	int countExhibitionsList(String brand, String theme);

	List<String> selectBrands();

	List<String> selectTheme();
}
