package com.shoppingmall.exhibition.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shoppingmall.exhibition.service.ImageStorageService;
import com.shoppingmall.exhibition.service.PtDetailService;
import com.shoppingmall.exhibition.vo.ProductPatternDetailVo;

import jakarta.validation.Valid;

@Controller
public class ProductPatternDetailController {
	
	@Autowired
	PtDetailService ptDetailService;
	
	@Autowired
	ImageStorageService imageService;
	
	// 상세 패턴 추가 (POST)
	@RequestMapping(value = "/admin/insert-ptDetail", method = RequestMethod.POST)
	public String insertPtDetail(@Valid ProductPatternDetailVo ptDetailVo,
								BindingResult bindingResult,
								@RequestParam(value = "imgFile", required = false) MultipartFile imgFile,
								RedirectAttributes redirectAttributes) throws Exception {
	
		// 추가 후엔 같은 패턴의 상세화면으로 redirect
		String backPage = "redirect:/admin/insert-pattern?prdgrIdx=" + ptDetailVo.getPrdgrIdx()
							+ "&prdptIdx=" + ptDetailVo.getPrdptIdx();
		
		// 화면 데이터 (기획전/패턴/상세패턴목록)은 GET 요청으로 다시 만듦
		if(bindingResult.hasErrors()) { // 오류문구와 함께 돌아감
			redirectAttributes.addFlashAttribute("msg", bindingResult.getAllErrors().get(0).getDefaultMessage());
			
			return backPage;
		}
		
		// 파일 먼저 저장 후 경로를 Vo에 담음
		try {
			ptDetailVo.setPtDetailImg(imageService.store(imgFile));
		} catch(IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("msg", e.getMessage());
			return backPage;
		}
		
		// 저장 후에도 경로가 존재하지 않으면 (=파일 선택이 되지 않은 것)
		if("img".equals(ptDetailVo.getPtDetailType()) && ptDetailVo.getPtDetailImg() == null) {
			redirectAttributes.addFlashAttribute("msg", "이미지 파일을 선택하세요.");
			return backPage;
		}
		
		// 체크 해제 (N)
		if(ptDetailVo.getPtDetailView() == null) ptDetailVo.setPtDetailView("N");
	
		ptDetailService.insertPtDetail(ptDetailVo);
		redirectAttributes.addFlashAttribute("msg", "상세 패턴이 추가되었습니다.");
	
		return backPage;
	}

	// 상세 패턴 삭제 (POST) : (prdgrIdx : 돌아갈 기획전)안의 (prdptIdx : 패턴) 중 상세패턴 삭제 로직
	@RequestMapping(value = "/admin/delete-ptDetail", method = RequestMethod.POST)
	public String deletePtDetail(@RequestParam("prdgrIdx") int prdgrIdx,
								@RequestParam("prdptIdx") int prdptIdx,
								@RequestParam(value = "ptDetailIdxList", required = false) List<Integer> ptDetailIdxList,
								RedirectAttributes redirectAttributes) throws Exception{
		
		String backPage = "redirect:/admin/insert-pattern?prdgrIdx=" + prdgrIdx
						+ "&prdptIdx=" + prdptIdx;
		
		// 서버 검증
		if(ptDetailIdxList == null || ptDetailIdxList.isEmpty()) {
			redirectAttributes.addFlashAttribute("msg", "삭제할 상세패턴을 선택하세요.");
			return backPage;
		}
		
		int count = ptDetailService.deletePtDetails(prdptIdx, ptDetailIdxList);
		redirectAttributes.addFlashAttribute("msg", count + "개의 상세패턴이 삭제되었습니다.");
		
		return backPage;
	}
}
