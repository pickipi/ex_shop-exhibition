package com.shoppingmall.exhibition.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shoppingmall.exhibition.service.ProductInfoService;
import com.shoppingmall.exhibition.vo.ProductInfoVo;

import jakarta.validation.Valid;

@Controller
public class ProductInfoController {
	
	@Autowired
	ProductInfoService productInfoService;
	
	private static final Logger logger = LoggerFactory.getLogger(ProductInfoController.class);
	
	// 상품 등록 폼
	@RequestMapping(value = "/admin/insert-product", method = RequestMethod.GET)
	public String insertProductForm(Model model) {
		model.addAttribute("productInfoVo", new ProductInfoVo());
		
		return "exhibition/insert-product";
	}
	
	// 상품 등록 로직
	@RequestMapping(value = "/admin/insert-product", method = RequestMethod.POST)
	public String insertProduct(@Valid ProductInfoVo productInfoVo,
								BindingResult bindingResult,
								RedirectAttributes redirectAttributes) throws Exception {
		
		if(bindingResult.hasErrors()) {
			return "exhibition/insert-product";
		}
		
		productInfoService.insertProduct(productInfoVo);
		redirectAttributes.addFlashAttribute("msg", "상품이 등록되었습니다.");
		logger.info("상품 등록 완료 : {} - {}, {}", productInfoVo.getPrdIdx(), productInfoVo.getPrdName(), productInfoVo.getPrdPrc());
		
		return "redirect:/admin/product-list";
	}
	
	// 상품 목록 화면
	@RequestMapping(value = "/admin/product-list", method = RequestMethod.GET)
	public String getAllProducts(Model model) throws Exception{
		List<ProductInfoVo> products = productInfoService.selectAllProductInfo();

		model.addAttribute("products", products);
		
		return "exhibition/product-list";
	}
}
