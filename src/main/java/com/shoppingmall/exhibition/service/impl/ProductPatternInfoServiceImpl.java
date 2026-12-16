package com.shoppingmall.exhibition.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.shoppingmall.exhibition.mapper.ProductPatternInfoMapper;
import com.shoppingmall.exhibition.service.ProductPatternInfoService;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

public class ProductPatternInfoServiceImpl implements ProductPatternInfoService{

	@Autowired
	ProductPatternInfoMapper prdptMapper;
	
	private static final Logger logger = LoggerFactory.getLogger(ProductPatternInfoServiceImpl.class);
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public int insertProductPattern(ProductPatternInfoVo prdptVo, ProductGroupInfoVo prdgrVo) throws Exception {
		int result = prdptMapper.insertProductPattern(prdptVo);
		
		if(result != 1) throw new IllegalStateException("패턴 등록 실패");
		
		logger.info("{}번 - 기획전명 : {}, 패턴타입 : {}, 패턴순서 : {}, 패턴전시여부 : {}"
				, prdptVo.getPrdptIdx()
				, prdgrVo.getPrdgrName()
				, prdptVo.getPrdptType()
				, prdptVo.getPrdptSort()
				, prdptVo.getPrdptView());
		
		return result;
	}
}
