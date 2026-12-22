package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductInfoVo;
import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

@Mapper
public interface ExhibitionDetailMapper {

	ProductGroupInfoVo selectExhibitionDetail(@Param("prdgrIdx") int prdgrIdx);

	List<ProductPatternInfoVo> selectExhibitionPatterns(@Param("prdgrIdx") int prdgrIdx);

	List<ProductPatternDetailVo> selectExhibitionPatternDetails(@Param("prdgrIdx") int prdgrIdx,
			@Param("prdptIdx") int prdptIdx);

	List<ProductInfoVo> selectExhibitionProducts(@Param("prdgrIdx") int prdgrIdx, @Param("category") String category,
			@Param("offset") int offset, @Param("size") int size);

	int countExhibitionProducts(@Param("prdgrIdx") int prdgrIdx, @Param("category") String category);

	List<String> selectCategories(@Param("prdgrIdx") int prdgrIdx);
}
