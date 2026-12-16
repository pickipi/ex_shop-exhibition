package com.shoppingmall.exhibition.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.shoppingmall.exhibition.mapper.ProductGroupInfoMapper;
import com.shoppingmall.exhibition.service.ProductGroupInfoService;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

public class ProductGroupInfoServiceImpl implements ProductGroupInfoService{

	@Autowired
	ProductGroupInfoMapper prdgrMapper;
	
	private static final Logger logger = LoggerFactory.getLogger(ProductGroupInfoServiceImpl.class);
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public int insertProductGroup(ProductGroupInfoVo prdgrVo) throws Exception {
		
		int result = prdgrMapper.insertProductGroup(prdgrVo);
		
		if(result != 1) throw new IllegalStateException("기획전 등록 실패");
		
		logger.info("{}번 - 등록할 기획전명 : {}, 기획전브랜드 : {}, 기획전테마 : {}, 기획전전시기간 : {}, 상품할인율 : {}, 기획전전시여부 : {}"
				, prdgrVo.getPrdgrIdx()
				, prdgrVo.getPrdgrName()
				, prdgrVo.getPrdgrBr()
				, prdgrVo.getPrdgrTm()
				, prdgrVo.getPrdgrPrriod()
				, prdgrVo.getPrdgrSale()
				, prdgrVo.getPrdgrView());
		
		return result;
	}
}
