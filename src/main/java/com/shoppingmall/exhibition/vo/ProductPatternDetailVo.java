package com.shoppingmall.exhibition.vo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ProductPatternDetailVo { // 상단상품패턴상세
	
	private int ptDetailIdx; // 상단패턴상세키
	
	@NotNull(message = "패턴을 선택하세요.")
	private Integer prdptIdx; // 상단패턴키
	
	@NotNull(message = "기획전을 선택하세요.")
	private Integer prdgrIdx; // 상품그룹키

	@NotNull(message = "상세타입을 선택하세요.")
	@Pattern(regexp = "img|text|movie", message = "상세타입을 선택하세요.")
	private String ptDetailType; // 상세타입
	
	private String ptDetailImg; // 상세이미지
	private String ptDetailDesc; // 상세설명
	private String ptDetailMv; // 상세동영상
	private String prdIdx; // 상품정보키
	private String ptDetailView; // 전시여부
	
	public int getPtDetailIdx() {
		return ptDetailIdx;
	}
	public void setPtDetailIdx(int ptDetailIdx) {
		this.ptDetailIdx = ptDetailIdx;
	}
	public Integer getPrdptIdx() {
		return prdptIdx;
	}
	public void setPrdptIdx(Integer prdptIdx) {
		this.prdptIdx = prdptIdx;
	}
	public Integer getPrdgrIdx() {
		return prdgrIdx;
	}
	public void setPrdgrIdx(Integer prdgrIdx) {
		this.prdgrIdx = prdgrIdx;
	}
	public String getPtDetailType() {
		return ptDetailType;
	}
	public void setPtDetailType(String ptDetailType) {
		this.ptDetailType = ptDetailType;
	}
	public String getPtDetailImg() {
		return ptDetailImg;
	}
	public void setPtDetailImg(String ptDetailImg) {
		this.ptDetailImg = ptDetailImg;
	}
	public String getPtDetailDesc() {
		return ptDetailDesc;
	}
	public void setPtDetailDesc(String ptDetailDesc) {
		this.ptDetailDesc = ptDetailDesc;
	}
	public String getPtDetailMv() {
		return ptDetailMv;
	}
	public void setPtDetailMv(String ptDetailMv) {
		this.ptDetailMv = ptDetailMv;
	}
	public String getPrdIdx() {
		return prdIdx;
	}
	public void setPrdIdx(String prdIdx) {
		this.prdIdx = prdIdx;
	}
	public String getPtDetailView() {
		return ptDetailView;
	}
	public void setPtDetailView(String ptDetailView) {
		this.ptDetailView = ptDetailView;
	}
}
