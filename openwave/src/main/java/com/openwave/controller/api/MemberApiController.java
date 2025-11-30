package com.openwave.controller.api;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.openwave.dto.member.LoginRequestDTO;
import com.openwave.dto.member.SessionUserDTO;
import com.openwave.dto.member.SignupRequestDTO;
import com.openwave.service.MemberService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@Log4j2
@RequestMapping("/api/member")
public class MemberApiController {

	private final MemberService memberService;
	
	@GetMapping("/check-username")
	public Map<String, Object> checkUsername(@RequestParam String username) {
		
		log.info("아이디 중복확인 컨트롤러 동작");
		log.info("요청 받은 username = {}", username);
		boolean available = memberService.checkUsername(username);
		
		log.info("아이디 사용 가능 여부 ={}", available);
		return Map.of("available", available);
	}
	
	@PostMapping("/signup")
	public Map<String, Object> signUp(@RequestBody SignupRequestDTO dto){
		
		log.info("회원가입 요청 DTO : {}", dto);
		return Map.of("result", memberService.registerMember(dto));
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDTO dto, HttpSession session) {
		
		SessionUserDTO user = memberService.login(dto.getUsername(), dto.getPassword());
		log.info("유저 정보 : {}", user);
		
		if(user == null) {
			return ResponseEntity.status(401).body(Map.of("message", "아이디 또는 비밀번호가 올바르지 않습니다."));
		}
		
		session.setAttribute("loginUser", user);
		
		return ResponseEntity.ok(Map.of("success", true));
	}
	
	@PostMapping("/logout")
	public ResponseEntity<?> logout(HttpSession session){
		
		session.invalidate();
		return ResponseEntity.ok().build();
	}
	
}
