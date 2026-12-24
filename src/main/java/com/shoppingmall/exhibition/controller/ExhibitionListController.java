package com.shoppingmall.exhibition.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

import com.shoppingmall.exhibition.service.ExhibitionListService;
import com.shoppingmall.exhibition.vo.ExhibitionListVo;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ExhibitionListController {
	private final ExhibitionListService service;

	@GetMapping("/exhibitions")
	public String exhibitionListPage(Model model) {

		model.addAttribute("brands", service.selectBrands());
		model.addAttribute("themes", service.selectTheme());

		return "exhibition-list";
	}

	@GetMapping("/api/exhibitions")
	@ResponseBody
	public Map<String, Object> selectExhibitionList(@RequestParam(value = "brand", required = false) String brand,
			@RequestParam(value = "theme", required = false) String theme,
			@RequestParam(value = "page", defaultValue = "1") int page) {

		final int size = 60;

		List<ExhibitionListVo> exhibitions = service.selectExhibitionList(brand, theme, page, size);

		int totalCount = service.countExhibitionsList(brand, theme);

		int totalPages = (int) Math.ceil((double) totalCount / size);

		if (page < 1 || page > Math.max(1, totalPages)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 페이지입니다.");
		}

		Map<String, Object> result = new HashMap<>();

		result.put("items", exhibitions);
		result.put("totalCount", totalCount);
		result.put("totalPages", totalPages);
		result.put("currentPage", page);
		result.put("size", size);

		return result;
	}
}
