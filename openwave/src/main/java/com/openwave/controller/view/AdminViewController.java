package com.openwave.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/openwave/admin")
public class AdminViewController {

	@GetMapping("")
	public String showAdminPage() {
		
		return "admin/admin-main";
	}
}
