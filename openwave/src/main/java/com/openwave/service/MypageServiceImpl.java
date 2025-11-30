package com.openwave.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.openwave.dto.mypage.InvestmentRequestSummaryDTO;
import com.openwave.dto.mypage.InvestmentSummaryDTO;
import com.openwave.dto.mypage.MypageResponseDTO;
import com.openwave.dto.mypage.ProposalSummaryDTO;
import com.openwave.mapper.MypageMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class MypageServiceImpl implements MypageService {

	private final MypageMapper mypageMapper;
	
	public MypageResponseDTO getMypageData(Long memberId) {
		
		Long myCompanyId = mypageMapper.findCompanyIdByMemberId(memberId);
		log.info("[MyPage] member id={}, myCompanyid={}", memberId, myCompanyId);
		
		MypageResponseDTO response = new MypageResponseDTO();
		
		response.setMember(mypageMapper.getMemberInfo(memberId));
		response.setCompany(mypageMapper.getCompanyInfo(myCompanyId));
		
		log.info("[Mypage] memberInfo= {}", response.getMember());
		log.info("[Mypage] companyInfo= {}", response.getCompany());
		
		
		List<ProposalSummaryDTO> proposals = mypageMapper.getProposalSummary(myCompanyId);
		proposals.forEach(p -> {
            if (p.getSenderCompanyName().equals(response.getCompany().getCompanyName())) {
                p.setType("SENT");
            } else {
                p.setType("RECEIVED");
            }
        });
		
		
		List<InvestmentRequestSummaryDTO> requests = mypageMapper.getInvestmentRequestSummary(myCompanyId);
        requests.forEach(r -> {
            if (r.getSenderCompanyName().equals(response.getCompany().getCompanyName())) {
                r.setType("SENT");
            } else {
                r.setType("RECEIVED");
            }
        });

        
        List<InvestmentSummaryDTO> investments = mypageMapper.getInvestmentSummary(myCompanyId);
        investments.forEach(i -> {
            if (i.getInvestorCompanyName().equals(response.getCompany().getCompanyName())) {
                i.setType("SENT");
            } else {
                i.setType("RECEIVED");
            }
        });
        
        log.info("[Mypage] proposalInfo= {}", response.getProposalSummary());
        log.info("[Mypage] investmentRequsetInfo= {}", response.getInvestmentRequestSummary());
        log.info("[Mypage] investmentInfo= {}", response.getInvestmentSummary());
        
        response.setProposalSummary(proposals);
        response.setInvestmentRequestSummary(requests);
        response.setInvestmentSummary(investments);
        
		return response;
	}
	
}
