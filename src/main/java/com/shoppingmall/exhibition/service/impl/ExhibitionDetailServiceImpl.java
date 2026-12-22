package com.shoppingmall.exhibition.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shoppingmall.exhibition.mapper.ExhibitionDetailMapper;
import com.shoppingmall.exhibition.service.ExhibitionDetailService;
import com.shoppingmall.exhibition.vo.ExhibitionPatternVo;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductInfoVo;
import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

@Service
public class ExhibitionDetailServiceImpl implements ExhibitionDetailService {

	private final ExhibitionDetailMapper mapper;

	public ExhibitionDetailServiceImpl(ExhibitionDetailMapper mapper) {
		this.mapper = mapper;
	}

	@Override
	public ProductGroupInfoVo selectExhibitionDetail(int prdgrIdx) {
		return mapper.selectExhibitionDetail(prdgrIdx);
	}

	@Override
	public List<ExhibitionPatternVo> selectExhibitionPatterns(int prdgrIdx) {
		List<ProductPatternInfoVo> patternInfos = mapper.selectExhibitionPatterns(prdgrIdx);

		List<ExhibitionPatternVo> exhibitionPatterns = new ArrayList<>();

		for (ProductPatternInfoVo patternInfo : patternInfos) {
			List<ProductPatternDetailVo> patternDetail = mapper
					.selectExhibitionPatternDetails(patternInfo.getPrdgrIdx(), patternInfo.getPrdptIdx());

			ExhibitionPatternVo pattern = new ExhibitionPatternVo();

			pattern.setPattern(patternInfo);
			pattern.setDetails(patternDetail);

			exhibitionPatterns.add(pattern);
		}

		return exhibitionPatterns;
	}

	@Override
	public List<ProductInfoVo> selectExhibitionProducts(int prdgrIdx, String category, int page, int size) {

		int offset = (page - 1) * size;

		return mapper.selectExhibitionProducts(prdgrIdx, category, offset, size);
	}

	@Override
	public int countExhibitionProducts(int prdgrIdx, String category) {
		return mapper.countExhibitionProducts(prdgrIdx, category);
	}

	@Override
	public List<String> selectCategories(int prdgrIdx) {
		return mapper.selectCategories(prdgrIdx);
	}
}
