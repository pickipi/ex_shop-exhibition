package com.shoppingmall.exhibition.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.shoppingmall.exhibition.service.ExhibitionDetailService;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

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
		model.addAttribute("exhibitionProducts", service.selectExhibitionProducts(prdgrIdx));

		return "exhibitions-detail";
	}
}
