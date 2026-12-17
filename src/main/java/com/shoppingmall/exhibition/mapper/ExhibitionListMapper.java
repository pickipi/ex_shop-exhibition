package com.shoppingmall.exhibition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.shoppingmall.exhibition.vo.ExhibitionListVO;

@Mapper
public interface ExhibitionListMapper {
	public List<ExhibitionListVO> selectExhibitionList(@Param("brand") String brand, @Param("theme") String theme,
			@Param("offset") int offset, @Param("size") int size);

	public int countExhibitionList(@Param("brand") String brand, @Param("theme") String theme);

	public List<String> selectBrands();

	public List<String> selectTheme();
}
