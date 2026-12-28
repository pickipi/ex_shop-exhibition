package com.shoppingmall.exhibition.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shoppingmall.exhibition.service.ProductGroupInfoService;
import com.shoppingmall.exhibition.service.ProductGroupProductService;
import com.shoppingmall.exhibition.service.ProductInfoService;

@Controller
public class ProductGroupProductController {

	@Autowired
	ProductGroupInfoService prdgrService; // 상품그룹전시상품 관련하여 기획전 필요
	
	@Autowired
	ProductInfoService prdService; // 상품 목록 (좌측)
	
	@Autowired
	ProductGroupProductService prdgrPrdService; // 전시상품 목록 (우측)
	
	
	@RequestMapping(value = "/admin/insert-group-product", method = RequestMethod.GET)
	public String insertGroupProductForm(@RequestParam(value = "prdgrIdx", required = false) Integer prdgrIdx
										, Model model) throws Exception {
		
		model.addAttribute("groups", prdgrService.selectProductGroupList());
		
		if(prdgrIdx != null) { // 기획전이 있는경우
			model.addAttribute("selectedGroup", prdgrService.selectProductGroup(prdgrIdx));
			model.addAttribute("products", prdService.selectProductsForGroup(prdgrIdx)); // 상품 목록 (좌측)
			model.addAttribute("groupProducts", prdgrPrdService.selectGroupProducts(prdgrIdx)); // 전시상품 목록 (우측)
		}
		
		return "exhibition/insert-group-product";
	}
	
	// 상품 담기 ( -> )
	@RequestMapping(value = "/admin/insert-group-product", method = RequestMethod.POST)
	public String insertGroupProducts(@RequestParam(value = "prdgrIdx") Integer prdgrIdx,
										@RequestParam(value = "prdIdxList", required = false) List<Integer> prdIdxList,
										RedirectAttributes redirectAttributes) throws Exception {
		
		String backPage = "redirect:/admin/insert-group-product?prdgrIdx=" + prdgrIdx;
		if(prdIdxList == null || prdIdxList.isEmpty()) {
			redirectAttributes.addFlashAttribute("msg", "담을 상품을 선택하세요.");
			return backPage;
		}
		
		int count = prdgrPrdService.insertGroupProducts(prdgrIdx, prdIdxList);
		redirectAttributes.addFlashAttribute("msg", count + "개의 상품을 담았습니다.");
		
		return backPage;
	}
	
	// 전시여부 수정 (POST)
	@RequestMapping(value = "/admin/update-group-product", method = RequestMethod.POST)
	public String updateGroupProducts(@RequestParam(value = "prdgrIdx") Integer prdgrIdx,
										@RequestParam(value = "viewIdxList", required = false) List<Integer> viewIdxList,
										RedirectAttributes redirectAttributes) throws Exception {
		
		prdgrPrdService.updateGroupProductViews(prdgrIdx, viewIdxList);
		redirectAttributes.addFlashAttribute("msg", "전시여부가 저장(수정)되었습니다.");
		
		return "redirect:/admin/insert-group-product?prdgrIdx=" + prdgrIdx;
	}
	
	// 기획전에서 상품 빼기 (POST)
	@RequestMapping(value = "/admin/delete-group-product", method = RequestMethod.POST)
	public String deleteGroupProducts(@RequestParam(value = "prdgrIdx") Integer prdgrIdx,
										@RequestParam(value = "prdgrPrdIdxList", required = false) List<Integer> prdgrPrdIdxList,
										RedirectAttributes redirectAttributes) throws Exception {
		
		String backPage = "redirect:/admin/insert-group-product?prdgrIdx=" + prdgrIdx;
		
		if(prdgrPrdIdxList == null || prdgrPrdIdxList.isEmpty()) { // 체크되지 않은상태의 (삭제할 상품) 조건
			redirectAttributes.addFlashAttribute("msg", "삭제할 상품을 선택하세요.");
			return backPage;
		}
		
		int count = prdgrPrdService.deleteGroupProducts(prdgrIdx, prdgrPrdIdxList);
		redirectAttributes.addFlashAttribute("msg", count + "개의 상품을 기획전에서 제외하였습니다.");

		return backPage;
	}
}
