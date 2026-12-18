package com.shoppingmall.exhibition.vo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ProductPatternInfoVo { // 상단상품패턴정보
	
	private int prdptIdx; // 상품패턴키
	
	@NotNull(message = "기획전을 선택하세요.")
	private Integer prdgrIdx; // 상품그룹키
	
	@NotNull(message = "패턴타입을 선택하세요.")
	@Pattern(regexp = "img1|img2|text|movie", message="패턴타입을 선택하세요.")
	private String prdptType; // 패턴타입
	
	@NotBlank(message = "패턴순서를 입력하세요.")
	@Min(value = 1, message = "패턴순서는 1 이상이어야 합니다.")
	private String prdptSort; // 패턴순서
	
	private String prdptView; // 전시여부
	
	public int getPrdptIdx() {
		return prdptIdx;
	}
	public void setPrdptIdx(int prdptIdx) {
		this.prdptIdx = prdptIdx;
	}
	public int getPrdgrIdx() {
		return prdgrIdx;
	}
	public void setPrdgrIdx(int prdgrIdx) {
		this.prdgrIdx = prdgrIdx;
	}
	public String getPrdptType() {
		return prdptType;
	}
	public void setPrdptType(String prdptType) {
		this.prdptType = prdptType;
	}
	public String getPrdptSort() {
		return prdptSort;
	}
	public void setPrdptSort(String prdptSort) {
		this.prdptSort = prdptSort;
	}
	public String getPrdptView() {
		return prdptView;
	}
	public void setPrdptView(String prdptView) {
		this.prdptView = prdptView;
	}
}
