package com.shoppingmall.exhibition.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shoppingmall.exhibition.mapper.ProductPatternDetailMapper;
import com.shoppingmall.exhibition.mapper.ProductPatternInfoMapper;
import com.shoppingmall.exhibition.service.ProductPatternInfoService;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

@Service
public class ProductPatternInfoServiceImpl implements ProductPatternInfoService{

	@Autowired
	ProductPatternInfoMapper prdptMapper;
	
	@Autowired
	ProductPatternDetailMapper ptDetailMapper;
	
	private static final Logger logger = LoggerFactory.getLogger(ProductPatternInfoServiceImpl.class);
	
	// 패턴 등록
	@Override
	@Transactional(rollbackFor = Exception.class)
	public int insertProductPattern(ProductPatternInfoVo prdptVo) throws Exception {
		int result = prdptMapper.insertProductPattern(prdptVo);
		
		if(result != 1) throw new IllegalStateException("패턴 등록 실패");
		
		logger.info("{}번 기획전의 {}번 패턴 - 패턴타입 : {}, 패턴순서 : {}, 패턴전시여부 : {}"
				, prdptVo.getPrdgrIdx()
				, prdptVo.getPrdptIdx()
				, prdptVo.getPrdptType()
				, prdptVo.getPrdptSort()
				, prdptVo.getPrdptView());
		
		return result;
	}
	
	// 패턴 리스트 조회
	@Override
	public List<ProductPatternInfoVo> selectPatternListByGroup(int prdgrIdx) throws Exception {
		return prdptMapper.selectPatternListByGroup(prdgrIdx);
	}
	
	// 패턴 삭제
	@Override
	@Transactional(rollbackFor = Exception.class) // (상세 패턴 삭제 + 패턴 삭제)를 한 트랜잭션으로 (하나라도 실패시 롤백) 
	public int deleteProductPatterns(int prdgrIdx, List<Integer> prdptIdxList) throws Exception {
		
		// 1) 상세 패턴 먼저 삭제 (개수 검사는 X (ex.상세 패턴 0개))
		int detailCount = ptDetailMapper.deletePtDetailsByPatterns(prdgrIdx, prdptIdxList);
		
		logger.info("{}번 기획전 패턴 {}의 상세 패턴 {}개 삭제", prdgrIdx, prdptIdxList, detailCount);
		
		// 2) 패턴 삭제
		int result = prdptMapper.deleteProductPatterns(prdgrIdx, prdptIdxList);
		int ptCount = prdptIdxList.size();
		
		// prdptIdxList.size() = 삭제할 패턴 순번이 담긴 크기만큼지워지지 않으면 예외 발생 
		if(result != ptCount) throw new IllegalStateException(ptCount + "개의 패턴 삭제 실패");
		
		logger.info("{}번 기획전의 패턴 삭제 : {} -> 성공", prdgrIdx, prdptIdxList);
		
		return result;
	}
}
