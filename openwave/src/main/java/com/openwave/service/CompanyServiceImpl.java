package com.openwave.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.company.CompanyDTO;
import com.openwave.dto.company.CompanyDetailResponse;
import com.openwave.dto.company.CompanyListItemDTO;
import com.openwave.dto.company.CompanyListResponseDTO;
import com.openwave.dto.company.CompanyNameResponse;
import com.openwave.dto.company.FieldTagDTO;
import com.openwave.dto.company.InvestorRegisterRequest;
import com.openwave.dto.company.TagGroupDTO;
import com.openwave.mapper.CompanyMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class CompanyServiceImpl implements CompanyService {

	private final CompanyMapper companyMapper;	 
    private final FileStorageService fileService;
	
	public CompanyListResponseDTO getCompanyList(String type, int page, int size) {
		
		int offset = (page - 1) * size;
		
		log.info("[CompanyList] 요청 type={} page={} size={} offset={}", type, page, size, offset);

		List<CompanyListItemDTO> list = companyMapper.findCompanyList(type, size, offset);
		
		int totalCount = companyMapper.countCompanyList(type);
		
        log.info("[CompanyList] totalCount={}", totalCount);

        for (CompanyListItemDTO dto : list) {

            // 로고
            if (dto.getLogoFileId() == null) {
                dto.setLogoUrl("/files/1");
            } else {
                dto.setLogoUrl("/files/" + dto.getLogoFileId());
            }

            // 대표 이미지
            if (dto.getCoverFileId() == null) {
                dto.setCoverUrl("/files/2");
            } else {
                dto.setCoverUrl("/files/" + dto.getCoverFileId());
            }
        }
        
        log.info("[CompanyList] 조회된 list = {}", list);
		
		return new CompanyListResponseDTO(list, page, size, totalCount);
	}
	

    public CompanyNameResponse getCompanyName(Long companyId) {	

        String name = companyMapper.findCompanyNameById(companyId);

        if (name == null) return null;

        return new CompanyNameResponse(companyId, name);
    }

    public CompanyNameResponse getMyCompanyName(Long memberId) {

        return companyMapper.findMyCompanyName(memberId);
    }
    
    public CompanyDetailResponse getDetail(Long companyId) {

        CompanyDetailResponse res = new CompanyDetailResponse();

        // 공통 정보
        CompanyDTO company = companyMapper.getCompany(companyId);
        res.setCompany(company);

        // 스타트업 정보
        if ("STARTUP".equals(company.getCompanyType())) {
            res.setStartup(companyMapper.getStartup(companyId));
            res.setServices(companyMapper.getServices(companyId));
        }

        // 투자사 정보
        if ("INVESTOR".equals(company.getCompanyType())) {
            res.setInvestor(companyMapper.getInvestor(companyId));
        }

        // 태그
        TagGroupDTO tags = new TagGroupDTO();
        tags.setDomain(companyMapper.getDomainTags(companyId));   // parent_id = 1
        tags.setTech(companyMapper.getTechTags(companyId));       // parent_id = 2
        tags.setStage(companyMapper.getStageTags(companyId));     // parent_id = 3
        res.setTags(tags);

        // 투자 내역
        res.setInvestments(companyMapper.getInvestments(companyId));

        return res;
    }
    
    @Override
    public List<FieldTagDTO> getAllTags() {
        
    	return companyMapper.findAllTags();
    }
    
    @Override
    @Transactional
    public void registerInvestor(InvestorRegisterRequest req, MultipartFile logo, MultipartFile cover, Long memberId) {

    // 1) 파일 저장
    Long logoFileId = fileService.store(logo);
    Long coverFileId = fileService.store(cover);

    // 2) 회사 저장
    CompanyDTO company = new CompanyDTO();
    company.setMemberId(memberId);
    company.setCompanyName(req.getCompanyName());
    company.setHomepage(req.getHomepage());
    company.setShortIntro(req.getShortIntro());
    company.setDescription(req.getDescription());
    company.setCompanyType("INVESTOR");
    company.setRegion(req.getRegion());
    company.setBusinessNumber(req.getBusinessNumber());
    company.setEstablishedAt(req.getEstablishedAt());
    company.setLogoFileId(logoFileId);
    company.setCoverFileId(coverFileId);

    companyMapper.insertCompany(company);

    // 새로 생성된 company_id
    Long companyId = company.getCompanyId();

    // 3) investor 테이블 저장
    companyMapper.insertInvestor(companyId, req.getScale());

    // 4) 태그 매핑 저장
    if (req.getTagIds() != null) {
        for (Long tagId : req.getTagIds()) {
            companyMapper.insertCompanyTag(companyId, tagId);
        }
    }
}
}
