package com.shoppingmall.exhibition.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.shoppingmall.exhibition.service.ProductInfoService;
import com.shoppingmall.exhibition.vo.ProductInfoVo;

@Controller
public class ProductInfoController {
	
	@Autowired
	ProductInfoService productInfoService;
	
	private static final Logger logger = LoggerFactory.getLogger(ProductInfoController.class);
	
	// TODO: 상품 등록 화면
	
	// 상품 목록 화면
	@RequestMapping(value = "/admin/product-list", method = RequestMethod.GET)
	public String getAllProducts(Model model) throws Exception{
		List<ProductInfoVo> products = productInfoService.selectAllProductInfo();

		model.addAttribute("products", products);
		
		return "exhibition/product-list";
	}
}
