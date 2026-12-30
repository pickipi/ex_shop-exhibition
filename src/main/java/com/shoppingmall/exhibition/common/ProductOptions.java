package com.shoppingmall.exhibition.common;

import java.util.List;

public final class ProductOptions { // 상속 금지
	public static final List<String> BRANDS = List.of("ADIDAS", "ARC'TERYX", "BEANPOLE", "BLACKYAK", "NIKE"
													, "GARMIN", "MONTBELL", "MILLET");
	
	public static final List<String> CATEGORIES = 
			List.of("아우터", "정장", "재킷/베스트", "원피스", "기타상의"
					, "팬츠", "스커트", "기타하의", "언더웨어", "비치웨어"
					, "유아", "패션잡화", "쥬얼리/시계", "가전제품", "화장품"
					, "식품", "홈제품",  "기타용품");
	
	private ProductOptions() {}
}
