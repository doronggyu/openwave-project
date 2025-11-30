package com.openwave.dto.mypage;

import java.util.List;

import lombok.Data;

@Data
public class MypageResponseDTO {

	private MemberInfoDTO member;
	private CompanyInfoDTO company;
	private List<ProposalSummaryDTO> proposalSummary;
	private List<InvestmentRequestSummaryDTO> investmentRequestSummary;
	private List<InvestmentSummaryDTO> investmentSummary;
}
