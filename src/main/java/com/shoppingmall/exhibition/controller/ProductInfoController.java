package com.shoppingmall.exhibition.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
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
	
	// 상품 등록 시 브랜드를 선택하도록  
	@ModelAttribute("brands")
	public List<String> brands() {
		return List.of("ADIDAS", "ARC'TERYX", "BEANPOLE", "BLACKYAK", "NIKE");
	}
	@ModelAttribute("category")
	public List<String> category() {
		return List.of("아우터", "정장", "재킷/베스트", "원피스", "기타상의"
						, "팬츠", "스커트", "기타하의", "언더웨어", "비치웨어"
						, "유아", "패션잡화", "쥬얼리/시계", "가전제품", "화장품"
						, "식품", "홈제품",  "기타용품");
	}
	
	// 상품 등록 폼
	@RequestMapping(value = "/admin/insert-product", method = RequestMethod.GET)
	public String insertProductForm(Model model) {
		ProductInfoVo productInfoVo = new ProductInfoVo();
		productInfoVo.setPrdView("Y"); // 체크된 상태로 시작
		model.addAttribute("productInfoVo", productInfoVo);
		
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
		
		if(productInfoVo.getPrdView() == null) productInfoVo.setPrdView("N");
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
