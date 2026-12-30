package com.shoppingmall.exhibition.vo;

public class ExhibitionProductVo {
	private int prdIdx;
	private String prdBr;
	private String prdCtgr;
	private String prdName;
	private String prdPrc;
	private String prdImg;
	private int salePrc;
	private int saleRate;

	public int getSaleRate() {
		return saleRate;
	}

	public void setSaleRate(int saleRate) {
		this.saleRate = saleRate;
	}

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

	public String getPrdImg() {
		return prdImg;
	}

	public void setPrdImg(String prdImg) {
		this.prdImg = prdImg;
	}

	public int getSalePrc() {
		return salePrc;
	}

	public void setSalePrc(int salePrc) {
		this.salePrc = salePrc;
	}

}
