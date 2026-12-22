package com.shoppingmall.exhibition.vo;

public class ProductGroupProductVo { // 상품그룹전시상품
	
	private int prdgrPrdIdx; // 전시상품키 (상품그룹상품키)
	private int prdgrIdx; // 상품그룹키
	private String prdIdx; // 전시상품정보키
	private String prdgrPrdView; // 상품전시여부
	
	// 화면 표시 데이터
	private String prdName; // PRODUCTINFO : JOIN
	private int prdPrc; // PRODUCTINFO : JOIN
	private int salePrc; // 할인가
	
	public int getPrdgrPrdIdx() {
		return prdgrPrdIdx;
	}
	public void setPrdgrPrdIdx(int prdgrPrdIdx) {
		this.prdgrPrdIdx = prdgrPrdIdx;
	}
	public int getPrdgrIdx() {
		return prdgrIdx;
	}
	public void setPrdgrIdx(int prdgrIdx) {
		this.prdgrIdx = prdgrIdx;
	}
	public String getPrdIdx() {
		return prdIdx;
	}
	public void setPrdIdx(String prdIdx) {
		this.prdIdx = prdIdx;
	}
	public String getPrdgrPrdView() {
		return prdgrPrdView;
	}
	public void setPrdgrPrdView(String prdgrPrdView) {
		this.prdgrPrdView = prdgrPrdView;
	}
	
	public String getPrdName() {
		return prdName;
	}
	public void setPrdName(String prdName) {
		this.prdName = prdName;
	}
	public int getPrdPrc() {
		return prdPrc;
	}
	public void setPrdPrc(int prdPrc) {
		this.prdPrc = prdPrc;
	}
	public int getSalePrc() {
		return salePrc;
	}
	public void setSalePrc(int salePrc) {
		this.salePrc = salePrc;
	}
}
