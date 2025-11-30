package com.openwave.controller.api;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.company.CompanyDetailResponse;
import com.openwave.dto.company.CompanyListResponseDTO;
import com.openwave.dto.company.CompanyNameResponse;
import com.openwave.dto.company.FieldTagDTO;
import com.openwave.dto.company.InvestorRegisterRequest;
import com.openwave.dto.member.SessionUserDTO;
import com.openwave.service.CompanyService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@Log4j2
@RequestMapping("/api/company")
public class CompanyApiController {

	private final CompanyService companyService;
	
	@GetMapping("/list")
	public CompanyListResponseDTO getCompanyList(
			@RequestParam String type, 
			@RequestParam(defaultValue ="1") int page, 
			@RequestParam(defaultValue = "9") int size
	) {
		return companyService.getCompanyList(type, page, size);
	}
	

    // ⭐ 상대 회사 이름 조회
    @GetMapping("/{companyId}")
    public ResponseEntity<?> getCompanyName(@PathVariable Long companyId) {

        CompanyNameResponse res = companyService.getCompanyName(companyId);

        if (res == null) {
            return ResponseEntity.badRequest().body("회사 정보 없음");
        }

        return ResponseEntity.ok(res);
    }

    // ⭐ 내 회사 이름 조회
    @GetMapping("/my")
    public ResponseEntity<?> getMyCompany(HttpSession session) {

    	 SessionUserDTO user = (SessionUserDTO) session.getAttribute("loginUser");

    	    if (user == null) {
    	        return ResponseEntity.status(401).body("로그인이 필요합니다.");
    	    }

    	    Long memberId = user.getMemberId();

        CompanyNameResponse res = companyService.getMyCompanyName(memberId);

        if (res == null) {
            return ResponseEntity.badRequest().body("회사 정보 없음");
        }

        return ResponseEntity.ok(res);
    }
    
    @GetMapping("/detail/{companyId}")
    public ResponseEntity<CompanyDetailResponse> getCompanyDetail(
            @PathVariable Long companyId) {

        return ResponseEntity.ok(
            companyService.getDetail(companyId)
        );
    }
    
    @GetMapping("/tags")
    public List<FieldTagDTO> getAllTags() {
        return companyService.getAllTags();
    }
    
    @PostMapping(value="/investor/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registerInvestor(
            @ModelAttribute InvestorRegisterRequest request,
            @RequestParam MultipartFile logoFile,
            @RequestParam MultipartFile coverFile,
            HttpSession session
    ) {
        SessionUserDTO user = (SessionUserDTO) session.getAttribute("loginUser");
        if (user == null) return ResponseEntity.status(401).body("로그인 필요");

        companyService.registerInvestor(request, logoFile, coverFile, user.getMemberId());
        return ResponseEntity.ok().build();
    }
}
