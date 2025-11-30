package com.openwave.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/openwave/member")
public class MemberViewController {
	
	@GetMapping("/signup")
    public String showSingUpPage() {
        
        return "member/signup";
    }
	
	@GetMapping("/login")
    public String showLoginPage() {
        
        return "member/login";
    }
	
	@GetMapping("/find-id")
    public String showFindIdPage() {
        
        return "member/find-id";
    }
	
	@GetMapping("/find-password")
    public String showFindPasswordPage() {
        
        return "member/find-password";
    }
}
