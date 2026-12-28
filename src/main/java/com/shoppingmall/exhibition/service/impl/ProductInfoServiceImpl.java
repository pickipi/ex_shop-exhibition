package com.shoppingmall.exhibition.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shoppingmall.exhibition.mapper.ProductInfoMapper;
import com.shoppingmall.exhibition.service.ProductInfoService;
import com.shoppingmall.exhibition.vo.ProductInfoVo;

@Service
public class ProductInfoServiceImpl implements ProductInfoService{
	
	@Autowired
	ProductInfoMapper productInfoMapper;
	
	private static final Logger logger = LoggerFactory.getLogger(ProductInfoServiceImpl.class);
	
	@Override
	public List<ProductInfoVo> selectAllProductInfo() throws Exception {
		
		List<ProductInfoVo> products = productInfoMapper.selectProductInfo();
		
		if(products.isEmpty()) { // 빈 리스트 조건 (null체크가 아닌 isEmpty()체크)
			logger.info("조회된 상품이 없습니다.");
		}
		
		for(ProductInfoVo prd : products) {
			logger.info("등록된 상품 : {}의 가격 : {}원", prd.getPrdName(), prd.getPrdPrc());
		}
		
		return products;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public int insertProduct(ProductInfoVo productInfoVo) throws Exception {
		int result = productInfoMapper.insertProduct(productInfoVo);
		
		if(result != 1) throw new IllegalStateException("상품 등록 실패");
		
		logger.info("{}번 - 등록할 상품명 : {}, 가격 : {}, 전시여부 : {}"
				, productInfoVo.getPrdIdx()
				, productInfoVo.getPrdName()
				, productInfoVo.getPrdPrc()
				, productInfoVo.getPrdView());
		
		return result;
	}
	
	@Override
	public List<ProductInfoVo> selectProductsForGroup(int prdgrIdx) throws Exception {
		return productInfoMapper.selectProductsForGroup(prdgrIdx);
	}
}
