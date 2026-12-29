package com.shoppingmall.exhibition.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shoppingmall.exhibition.mapper.ExhibitionDetailMapper;
import com.shoppingmall.exhibition.service.ExhibitionDetailService;
import com.shoppingmall.exhibition.vo.ExhibitionPatternVo;
import com.shoppingmall.exhibition.vo.ExhibitionProductVo;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductInfoVo;
import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

@Service
public class ExhibitionDetailServiceImpl implements ExhibitionDetailService {

	private final ExhibitionDetailMapper mapper;

	public ExhibitionDetailServiceImpl(ExhibitionDetailMapper mapper) {
		this.mapper = mapper;
	}

	@Override
	public ProductGroupInfoVo selectExhibitionDetail(int prdgrIdx) {
		return mapper.selectExhibitionDetail(prdgrIdx);
	}

	@Override
	public List<ExhibitionPatternVo> selectExhibitionPatterns(int prdgrIdx) {
		List<ProductPatternInfoVo> patternInfos = mapper.selectExhibitionPatterns(prdgrIdx);

		List<ExhibitionPatternVo> exhibitionPatterns = new ArrayList<>();

		for (ProductPatternInfoVo patternInfo : patternInfos) {
			List<ProductPatternDetailVo> patternDetail = mapper
					.selectExhibitionPatternDetails(patternInfo.getPrdgrIdx(), patternInfo.getPrdptIdx());

			ExhibitionPatternVo pattern = new ExhibitionPatternVo();

			pattern.setPattern(patternInfo);
			pattern.setDetails(patternDetail);

			exhibitionPatterns.add(pattern);
		}

		return exhibitionPatterns;
	}

	@Override
	public List<ExhibitionProductVo> selectExhibitionProducts(int prdgrIdx, String category, int page, int size,
			String sale) {

		int offset = (page - 1) * size;

		List<ProductInfoVo> products = mapper.selectExhibitionProducts(prdgrIdx, category, offset, size);

		List<ExhibitionProductVo> exhibitionProducts = new ArrayList<>();

		int saleRate = sale == null ? 0 : Integer.parseInt(sale);

		for (ProductInfoVo product : products) {

			ExhibitionProductVo exhibitionProduct = new ExhibitionProductVo();

			exhibitionProduct.setPrdIdx(product.getPrdIdx());
			exhibitionProduct.setPrdBr(product.getPrdBr());
			exhibitionProduct.setPrdCtgr(product.getPrdCtgr());
			exhibitionProduct.setPrdName(product.getPrdName());
			exhibitionProduct.setPrdPrc(product.getPrdPrc());
			exhibitionProduct.setPrdImg(product.getPrdImg());
			exhibitionProduct.setSaleRate(saleRate);

			int price = Integer.parseInt(product.getPrdPrc());
			int salePrc = (int) (price * (100L - saleRate) / 100);

			exhibitionProduct.setSalePrc(salePrc);

			exhibitionProducts.add(exhibitionProduct);
		}

		return exhibitionProducts;
	}

	@Override
	public int countExhibitionProducts(int prdgrIdx, String category) {
		return mapper.countExhibitionProducts(prdgrIdx, category);
	}

	@Override
	public List<String> selectCategories(int prdgrIdx) {
		return mapper.selectCategories(prdgrIdx);
	}
}
