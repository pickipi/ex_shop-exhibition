package com.shoppingmall.exhibition.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shoppingmall.exhibition.mapper.ProductPatternDetailMapper;
import com.shoppingmall.exhibition.service.PtDetailService;
import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;

@Service
public class PtDetailServiceImpl implements PtDetailService{

	@Autowired
	ProductPatternDetailMapper ptDetailMapper;
	
	private static final Logger logger = LoggerFactory.getLogger(PtDetailServiceImpl.class);

	// 상세 패턴 등록
	@Override
	@Transactional(rollbackFor = Exception.class)
	public int insertPtDetail(ProductPatternDetailVo ptDetailVo) throws Exception {
		int result = ptDetailMapper.insertPtDetail(ptDetailVo);
		
		logger.info("{}번 패턴에 상세 패턴 등록 : {}번"
				, ptDetailVo.getPrdptIdx()
				, ptDetailVo.getPtDetailIdx());
		
		return result;
	}
	
	// 상세 패턴 목록 조회
	@Override
	public List<ProductPatternDetailVo> selectPtDetailList(int prdptIdx) throws Exception {
		return ptDetailMapper.selectPtDetailList(prdptIdx);
	}

	// 상세패턴 삭제
	@Override
	@Transactional(rollbackFor = Exception.class)
	public int deletePtDetails(int prdptIdx, List<Integer> ptDetailIdxList) throws Exception {
		int result = ptDetailMapper.deletePtDetails(prdptIdx, ptDetailIdxList);
		int deleteCount = ptDetailIdxList.size();
		
		if(result != deleteCount) throw new IllegalStateException(deleteCount + "개의 상세패턴 삭제 실패");
		
		logger.info("{}번 패턴의 상세 패턴 삭제 : {} -> 성공", prdptIdx, ptDetailIdxList);
		
		return result;
	}
}
