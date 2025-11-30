package com.openwave.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.openwave.dto.mypage.CompanyInfoDTO;
import com.openwave.dto.mypage.InvestmentRequestSummaryDTO;
import com.openwave.dto.mypage.InvestmentSummaryDTO;
import com.openwave.dto.mypage.MemberInfoDTO;
import com.openwave.dto.mypage.ProposalSummaryDTO;

@Mapper
public interface MypageMapper {

	Long findCompanyIdByMemberId(Long memberId);
	
	MemberInfoDTO getMemberInfo(Long memberId);
	
	CompanyInfoDTO getCompanyInfo(Long companyId);
	
	List<ProposalSummaryDTO> getProposalSummary(Long myCompanyId);
	
	List<InvestmentRequestSummaryDTO> getInvestmentRequestSummary(Long myCompanyId);
	
	List<InvestmentSummaryDTO> getInvestmentSummary(Long myCompanyId);	
}
