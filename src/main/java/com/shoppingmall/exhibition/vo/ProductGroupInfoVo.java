package com.shoppingmall.exhibition.vo;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductGroupInfoVo { // 상품그룹
	
	private int prdgrIdx; // 인덱스
	private String prdgrBr; // 브랜드
	private String prdgrTm; // 테마
	
	@NotBlank(message = "기획전명을 입력하세요.")
	private String prdgrName; // 상품그룹명
	
	private String prdgrImg; // 이미지
	private String prdgrView; // 전시여부
	private String prdgrPrriod; // 전시기간
	
	@NotBlank(message = "할인율을 입력하세요.")
	@Min(value=0) @Max(value=100, message="할인율은 0~100사이로 입력해주세요.")
	private String prdgrSale; // 할인율
	
	public int getPrdgrIdx() {
		return prdgrIdx;
	}
	public void setPrdgrIdx(int prdgrIdx) {
		this.prdgrIdx = prdgrIdx;
	}
	public String getPrdgrBr() {
		return prdgrBr;
	}
	public void setPrdgrBr(String prdgrBr) {
		this.prdgrBr = prdgrBr;
	}
	public String getPrdgrTm() {
		return prdgrTm;
	}
	public void setPrdgrTm(String prdgrTm) {
		this.prdgrTm = prdgrTm;
	}
	public String getPrdgrName() {
		return prdgrName;
	}
	public void setPrdgrName(String prdgrName) {
		this.prdgrName = prdgrName;
	}
	public String getPrdgrImg() {
		return prdgrImg;
	}
	public void setPrdgrImg(String prdgrImg) {
		this.prdgrImg = prdgrImg;
	}
	public String getPrdgrView() {
		return prdgrView;
	}
	public void setPrdgrView(String prdgrView) {
		this.prdgrView = prdgrView;
	}
	public String getPrdgrPrriod() {
		return prdgrPrriod;
	}
	public void setPrdgrPrriod(String prdgrPrriod) {
		this.prdgrPrriod = prdgrPrriod;
	}
	public String getPrdgrSale() {
		return prdgrSale;
	}
	public void setPrdgrSale(String prdgrSale) {
		this.prdgrSale = prdgrSale;
	}
}
