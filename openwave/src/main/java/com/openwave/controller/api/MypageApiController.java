package com.openwave.controller.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.openwave.dto.member.SessionUserDTO;
import com.openwave.dto.mypage.MypageResponseDTO;
import com.openwave.service.MypageService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RequestMapping("/api/mypage")
@Log4j2
@RequiredArgsConstructor
@RestController
public class MypageApiController {

	private final MypageService mypageService;
	
	@GetMapping("/data")
	public MypageResponseDTO getMypageData(HttpSession session) {
		
	    SessionUserDTO user = (SessionUserDTO) session.getAttribute("loginUser");

	    if (user == null) {
	        // 비로그인 상태 → 401 반환 or 빈 데이터 반환 선택 가능
	        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
	    }

	    return mypageService.getMypageData(user.getMemberId());
	}
}
