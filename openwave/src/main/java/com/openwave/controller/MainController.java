package com.openwave.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/openwave")
public class MainController {
	
	@GetMapping("")
    public String showMainPage() {
        
        return "main";
    }
}
