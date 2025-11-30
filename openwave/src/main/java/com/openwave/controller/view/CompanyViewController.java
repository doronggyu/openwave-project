package com.openwave.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/openwave/company")
public class CompanyViewController {

	@GetMapping("/list")
	public String showCompanyListPage() {
		
		return "company/company-list";
	}
	
	@GetMapping("/detail/{companyId}")
	public String showCompanyDetailPage(@PathVariable Long companyId) {
		
		return "company/company-detail";
	}
	
	@GetMapping("/investor/register")
	public String showInvestorRegisterPage() {
		
		return"company/investor-register";
	}
	
	@GetMapping("/startup/register")
	public String showStartupRegisterPage() {
		
		return"company/startup-register";
	}
}
