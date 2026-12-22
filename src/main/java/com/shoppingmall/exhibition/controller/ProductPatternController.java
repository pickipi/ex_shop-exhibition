package com.shoppingmall.exhibition.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shoppingmall.exhibition.service.ProductGroupInfoService;
import com.shoppingmall.exhibition.service.ProductPatternInfoService;
import com.shoppingmall.exhibition.service.PtDetailService;
import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;
import com.shoppingmall.exhibition.vo.ProductPatternInfoVo;

import jakarta.validation.Valid;

@Controller
public class ProductPatternController {
	@Autowired
	ProductGroupInfoService prdgrService;

	@Autowired
	ProductPatternInfoService prdptService;
	
	@Autowired
	PtDetailService ptDetailService;
	
	// 패턴타입 (값 : 화면 표시명)
	@ModelAttribute("patternTypes")
	public Map<String, String> patternTypes() {
		Map<String, String> types = new LinkedHashMap<>(); // 넣은 순서대로 select에 조회 (순서보장)
		types.put("img1", "2단 이미지");
		types.put("img2", "4단 이미지");
		types.put("text", "텍스트");
		types.put("movie", "동영상");
		return types;
	}

	// 패턴 등록 화면 (GET)
	@RequestMapping(value = "/admin/insert-pattern", method = RequestMethod.GET)
	public String insertPatternForm(@RequestParam(value = "prdgrIdx", required = false) Integer prdgrIdx,
									@RequestParam(value = "prdptIdx", required = false) Integer prdptIdx,
									Model model) throws Exception { // null검사를 위해 Integer타입

		ProductPatternInfoVo prdptVo = new ProductPatternInfoVo();
		prdptVo.setPrdptView("Y"); // 전시여부 기본값 = 전시
		
		prdptVo.setPrdgrIdx(prdgrIdx); // select에서 해당 기획전이 선택된 상태로
		model.addAttribute("productPatternInfoVo", prdptVo);
		addPatternPageData(prdgrIdx, model);
		
		// 패턴 리스트의 [상세]버튼을 눌렀을때 로직
		if(prdgrIdx != null && prdptIdx != null) {
			ProductPatternDetailVo ptDetailVo = new ProductPatternDetailVo();
			ptDetailVo.setPrdgrIdx(prdgrIdx); 
			ptDetailVo.setPrdptIdx(prdptIdx); // 추가 form의 hidden값을 위함
			ptDetailVo.setPtDetailView("Y"); // 전시여부는 기본값 '체크'
			model.addAttribute("productPatternDetailVo", ptDetailVo); // 추가 form의 th:object
			model.addAttribute("selectedPtIdx", prdptIdx); 
			model.addAttribute("ptDetails", ptDetailService.selectPtDetailList(prdptIdx)); // 상세 리스트
		}
		
		return "exhibition/insert-pattern";
	}
	
	// 패턴상세타입 select 값 (이미지 / 텍스트 / 동영상) <-> 패턴타입과는 다른 패턴상세타입
	@ModelAttribute("ptDetailTypes")
	public Map<String, String> ptDetailTypes(){
		Map<String, String> types = new LinkedHashMap<>();
		types.put("img", "이미지");
		types.put("text", "텍스트");
		types.put("movie", "동영상");
		return types;
	}

	private void addPatternPageData(Integer prdgrIdx, Model model) throws Exception{
		if(prdgrIdx != null) {
			model.addAttribute("selectedGroup", prdgrService.selectProductGroup(prdgrIdx));
			model.addAttribute("patterns", prdptService.selectPatternListByGroup(prdgrIdx));
		}
		model.addAttribute("groups", prdgrService.selectProductGroupList());
	}

	// 패턴 추가 (POST) - 등록 후 같은 기획전 화면으로 돌아가 리스트에 바로 보이게
	@RequestMapping(value = "/admin/insert-pattern", method = RequestMethod.POST)
	public String insertPattern(@Valid ProductPatternInfoVo prdptVo,
								BindingResult bindingResult,
								Model model,
								RedirectAttributes redirectAttributes) throws Exception {

		if(bindingResult.hasErrors()) {
			addPatternPageData(prdptVo.getPrdgrIdx(), model);
			return "exhibition/insert-pattern";
		}
		
		if(prdptVo.getPrdptView() == null) prdptVo.setPrdptView("N");

		prdptService.insertProductPattern(prdptVo);
		redirectAttributes.addFlashAttribute("msg", "패턴이 추가되었습니다.");

		return "redirect:/admin/insert-pattern?prdgrIdx=" + prdptVo.getPrdgrIdx();
	}
	
	// 패턴 삭제 (POST)
	@RequestMapping(value = "/admin/delete-pattern", method = RequestMethod.POST)
	public String deletePattern(@RequestParam("prdgrIdx") int prdgrIdx,
								@RequestParam(value = "prdptIdxList", required = false) List<Integer> prdptIdxList,
								RedirectAttributes redirectAttributes) throws Exception{
		
		// 서버 검증
		if(prdptIdxList == null || prdptIdxList.isEmpty()) {
			redirectAttributes.addFlashAttribute("msg", "삭제할 패턴을 선택하세요.");
			return "redirect:/admin/insert-pattern?prdgrIdx=" + prdgrIdx;
		}
		
		int count = prdptService.deleteProductPatterns(prdgrIdx, prdptIdxList);
		redirectAttributes.addFlashAttribute("msg", count + "개의 패턴이 삭제되었습니다.");
		
		return "redirect:/admin/insert-pattern?prdgrIdx=" + prdgrIdx;
	}
}
