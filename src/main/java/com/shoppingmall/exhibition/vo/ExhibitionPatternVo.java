package com.shoppingmall.exhibition.vo;

import java.util.List;

public class ExhibitionPatternVo {
	private ProductPatternInfoVo pattern;
	private List<ProductPatternDetailVo> details;

	public ProductPatternInfoVo getPattern() {
		return pattern;
	}

	public void setPattern(ProductPatternInfoVo pattern) {
		this.pattern = pattern;
	}

	public List<ProductPatternDetailVo> getDetails() {
		return details;
	}

	public void setDetails(List<ProductPatternDetailVo> details) {
		this.details = details;
	}

}
