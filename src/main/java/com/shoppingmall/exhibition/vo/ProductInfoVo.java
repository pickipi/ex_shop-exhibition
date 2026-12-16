package com.shoppingmall.exhibition.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ProductInfoVo { // 상품정보
	
	private int prdIdx; // 상품정보키
	private String prdBr; // 상품브랜드
	private String prdCtgr; // 상품카테고리
	
	@NotBlank(message = "상품명을 입력하세요.")
	private String prdName;

	@NotBlank(message = "가격을 입력하세요.")
	@Pattern(regexp = "\\d+", message = "가격은 숫자만 입력하세요.")
	private String prdPrc; // 상품가격
	
	private String prdView; // 상품전시여부
	private String prdImg; // 상품이미지
	
	public int getPrdIdx() {
		return prdIdx;
	}
	public void setPrdIdx(int prdIdx) {
		this.prdIdx = prdIdx;
	}
	public String getPrdBr() {
		return prdBr;
	}
	public void setPrdBr(String prdBr) {
		this.prdBr = prdBr;
	}
	public String getPrdCtgr() {
		return prdCtgr;
	}
	public void setPrdCtgr(String prdCtgr) {
		this.prdCtgr = prdCtgr;
	}
	public String getPrdName() {
		return prdName;
	}
	public void setPrdName(String prdName) {
		this.prdName = prdName;
	}
	public String getPrdPrc() {
		return prdPrc;
	}
	public void setPrdPrc(String prdPrc) {
		this.prdPrc = prdPrc;
	}
	public String getPrdView() {
		return prdView;
	}
	public void setPrdView(String prdView) {
		this.prdView = prdView;
	}
	public String getPrdImg() {
		return prdImg;
	}
	public void setPrdImg(String prdImg) {
		this.prdImg = prdImg;
	}
}
