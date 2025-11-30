package com.openwave.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/openwave/mypage")
public class MypageViewController {

	@GetMapping("")
	public String showMyPage() {
		
		return "member/mypage";
	}
}
