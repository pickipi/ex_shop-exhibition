package com.shoppingmall.exhibition.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shoppingmall.exhibition.mapper.ExhibitionListMapper;
import com.shoppingmall.exhibition.vo.ExhibitionListVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExhibitionListService {

	private final ExhibitionListMapper mapper;

	public List<ExhibitionListVO> selectExhibitionList(String brand, String theme, int page, int size) {

		int offset = (page - 1) * size;
		List<ExhibitionListVO> exhibitionList = mapper.selectExhibitionList(brand, theme, offset, size);

		return exhibitionList;
	}

	public int countExhibitionsList(String brand, String theme) {

		return mapper.countExhibitionList(brand, theme);
	}

	public List<String> selectBrands() {
		List<String> brandsList = mapper.selectBrands();

		return brandsList;
	}

	public List<String> selectTheme() {
		List<String> themeList = mapper.selectTheme();

		return themeList;
	}
}
