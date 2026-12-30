package com.shoppingmall.exhibition.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shoppingmall.exhibition.common.ProductOptions;
import com.shoppingmall.exhibition.service.ImageStorageService;
import com.shoppingmall.exhibition.service.ProductGroupInfoService;
import com.shoppingmall.exhibition.vo.ProductGroupInfoVo;

import jakarta.validation.Valid;

@Controller
public class ProductGroupController { // 기획전(상품그룹) 컨트롤러
	
	@Autowired
	ProductGroupInfoService prdgrService;
	
	@Autowired
	ImageStorageService imageService;
	
	// 기획전 브랜드 그룹
	@ModelAttribute("brands")
	public List<String> brands() {
		return ProductOptions.BRANDS;
	}
	
	// 기획전 테마 그룹
	@ModelAttribute("themes")
	public List<String> themes() {
		return List.of("NEW ARRIVAL", "26FW NEW", "OUTLET", "BLACKFRIDAY", "SUPER WEEK");
	}
	
	// 기획전 등록 폼 (GET)
	@RequestMapping(value = "/admin/insert-productgroup", method = RequestMethod.GET)
	public String insertProductGroupForm(Model model) {
		ProductGroupInfoVo prdgrVo = new ProductGroupInfoVo();
		prdgrVo.setPrdgrView("Y"); // 전시여부 기본값 = 전시 (체크된 상태로 시작)
		model.addAttribute("productGroupInfoVo", prdgrVo);

		return "exhibition/insert-productgroup";
	}
	
	// 기획전 등록 로직 (POST)
	@RequestMapping(value = "/admin/insert-productgroup", method = RequestMethod.POST)
	public String insertProductGroup(@Valid ProductGroupInfoVo prdgrVo,
								BindingResult bindingResult,
								@RequestParam(value = "imgFile", required = false) MultipartFile imgFile,
								RedirectAttributes redirectAttributes) throws Exception {
		
		// (전시시작일 < 전시종료일) 검증 로직 추가
		if(prdgrVo.getPrdgrStart() != null 
		&& prdgrVo.getPrdgrEnd() != null 
		&& (prdgrVo.getPrdgrEnd().isBefore(prdgrVo.getPrdgrStart()))){
			bindingResult.rejectValue("prdgrEnd", "dateRange", "종료일은 시작일보다 빠를 수 없습니다.");
		}
		
		if(bindingResult.hasErrors()) {
			return "exhibition/insert-productgroup";
		}
		
		try {
			prdgrVo.setPrdgrImg(imageService.store(imgFile)); // 저장 후 Vo에 경로를 담음
		} catch(IllegalArgumentException e) {
			bindingResult.rejectValue("prdgrImg", "imageType", e.getMessage());
			return "exhibition/insert-productgroup";
		}
		
		// 체크박스는 체크 해제 시 값이 넘어오지 않아 null -> 미전시(N)
		if(prdgrVo.getPrdgrView() == null) prdgrVo.setPrdgrView("N");

		prdgrService.insertProductGroup(prdgrVo); // selectKey로 prdgrIdx가 채워짐
		redirectAttributes.addFlashAttribute("msg", "기획전이 등록되었습니다. 상단 패턴을 추가하세요.");

		// 등록한 기획전이 선택된 상태로 패턴 등록 화면으로 이동
		return "redirect:/admin/insert-pattern?prdgrIdx=" + prdgrVo.getPrdgrIdx();
	}
}
