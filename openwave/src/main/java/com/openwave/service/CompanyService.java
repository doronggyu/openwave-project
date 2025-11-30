package com.openwave.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.company.CompanyDetailResponse;
import com.openwave.dto.company.CompanyListResponseDTO;
import com.openwave.dto.company.CompanyNameResponse;
import com.openwave.dto.company.FieldTagDTO;
import com.openwave.dto.company.InvestorRegisterRequest;

public interface CompanyService {

	public CompanyListResponseDTO getCompanyList(String type, int page, int size);
	
	public CompanyNameResponse getCompanyName(Long companyId);
	
	public CompanyNameResponse getMyCompanyName(Long memberId);
	
	public CompanyDetailResponse getDetail(Long companyId);
	
    List<FieldTagDTO> getAllTags();
    
    public void registerInvestor(InvestorRegisterRequest req, MultipartFile logo, MultipartFile cover, Long memberId);
}
