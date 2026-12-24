package com.shoppingmall.exhibition.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shoppingmall.exhibition.mapper.ProductGroupInfoMapper;
import com.shoppingmall.exhibition.mapper.ProductGroupProductMapper;
import com.shoppingmall.exhibition.mapper.ProductInfoMapper;
import com.shoppingmall.exhibition.service.ProductGroupProductService;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductGroupProductVo;
import com.shoppingmall.exhibition.vo.ProductInfoVo;

@Service
public class ProductGroupProductServiceImpl implements ProductGroupProductService{

	@Autowired
	ProductGroupProductMapper prdgrPrdMapper;
	
	@Autowired
	ProductGroupInfoMapper prdgrMapper; // 할인율 조회용
	
	@Autowired
	ProductInfoMapper prdMapper; // 담을 수 있는 상품 조회용
	
	private static final Logger logger = LoggerFactory.getLogger(ProductGroupProductServiceImpl.class);
	
	@Override
	public List<ProductGroupProductVo> selectGroupProducts(int prdgrIdx) throws Exception {

		List<ProductGroupProductVo> products = prdgrPrdMapper.selectGroupProducts(prdgrIdx);
		
		if(products.isEmpty()) return products;
		
		// 할인율 계산
		ProductGroupInfoVo group = prdgrMapper.selectProductGroup(prdgrIdx);
		int sale = group.getPrdgrSale() == null ? 0 : Integer.parseInt(group.getPrdgrSale());
		
		for(ProductGroupProductVo prd : products) {
			prd.setSalePrc((int) (prd.getPrdPrc() * (100L - sale) / 100));
		}
		
		return products;
	}

	@Override
	@Transactional(rollbackFor = Exception.class) // 하나라도 실패하면 전부 롤백
	public int insertGroupProducts(int prdgrIdx, List<Integer> prdIdxList) throws Exception {
		
		// 중복 담기 방지, 담을 수 있는 상품번호 체크
		List<Integer> selectable = new ArrayList<>();
		for(ProductInfoVo prd : prdMapper.selectProductsForGroup(prdgrIdx)) {
			selectable.add(prd.getPrdIdx());
		}
		
		int count = 0;
		
		for(Integer prdIdx : prdIdxList) {
			if(!selectable.contains(prdIdx)) continue; // 이미 담긴 상품이거나 브랜드가 다르면 건너뜀
			
			ProductGroupProductVo prdgrPrdVo = new ProductGroupProductVo();
			prdgrPrdVo.setPrdgrIdx(prdgrIdx);
			prdgrPrdVo.setPrdIdx(String.valueOf(prdIdx)); // PRDIDX가 String 타입
			prdgrPrdVo.setPrdgrPrdView("Y"); // 전시여부 기본값 : Y
			
			int result = prdgrPrdMapper.insertGroupProduct(prdgrPrdVo);
			if(result != 1) throw new IllegalStateException(prdIdx + "번 상품 담기 실패");
			
			count += result;
		}

		logger.info("{}번 기획전에 상품 {} 담기 -> {}개 성공", prdgrIdx, prdIdxList, count);
		
		return count;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public int updateGroupProductViews(int prdgrIdx, List<Integer> viewIdxList) throws Exception {
		int result = prdgrPrdMapper.updateGroupProductViews(prdgrIdx, viewIdxList);
		
		logger.info("{}번 기획전 상품 {}개의 전시여부 저장 (전시 : {})", prdgrIdx, result, viewIdxList);
		
		return result;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public int deleteGroupProducts(int prdgrIdx, List<Integer> prdgrPrdIdxList) throws Exception {
		int result = prdgrPrdMapper.deleteGroupProducts(prdgrIdx, prdgrPrdIdxList);
		
		int deleteCount = prdgrPrdIdxList.size();
		if(result != deleteCount) throw new IllegalStateException(deleteCount + "개의 기획전 상품 삭제 실패");
		
		logger.info("{}번 기획전의 상품 삭제 : {} -> 성공", prdgrIdx, prdgrPrdIdxList);
		
		return result;
	}
}
