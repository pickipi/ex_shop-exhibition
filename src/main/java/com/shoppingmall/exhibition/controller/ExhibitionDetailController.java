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

import com.shoppingmall.exhibition.service.ExhibitionDetailService;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;
import com.shoppingmall.exhibition.vo.ProductInfoVo;

@Controller
public class ExhibitionDetailController {
	private final ExhibitionDetailService service;

	public ExhibitionDetailController(ExhibitionDetailService service) {
		this.service = service;
	}

	@GetMapping("/exhibitions/detail")
	public String exhibitionDetailPage(@RequestParam int prdgrIdx, Model model) {

		ProductGroupInfoVo exhibitionDetail = service.selectExhibitionDetail(prdgrIdx);

		if (exhibitionDetail == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 기획전입니다.");
		}

		model.addAttribute("exhibitionDetail", exhibitionDetail);
		model.addAttribute("exhibitionPatterns", service.selectExhibitionPatterns(prdgrIdx));
		model.addAttribute("categories", service.selectCategories(prdgrIdx));

		return "exhibition-detail";
	}

	@ResponseBody
	@GetMapping("/api/exhibitions/detail/products")
	public Map<String, Object> exhibitionProducts(@RequestParam int prdgrIdx,
			@RequestParam(defaultValue = "") String category, @RequestParam(defaultValue = "1") int page) {

		final int size = 20;

		if (page < 1) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "잘못된 페이지 번호입니다.");
		}

		if (service.selectExhibitionDetail(prdgrIdx) == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 기획상품입니다.");
		}

		int totalCount = service.countExhibitionProducts(prdgrIdx, category);

		int totalPages = (int) Math.ceil((double) totalCount / size);

		if (page > Math.max(1, totalPages)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 페이지입니다.");
		}

		List<ProductInfoVo> products = service.selectExhibitionProducts(prdgrIdx, category, page, size);

		Map<String, Object> result = new HashMap<>();

		result.put("items", products);
		result.put("totalCount", totalCount);
		result.put("totalPages", totalPages);
		result.put("currentPage", page);
		result.put("size", size);

		return result;
	}
}
