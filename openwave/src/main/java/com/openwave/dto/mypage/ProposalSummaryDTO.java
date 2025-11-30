package com.openwave.dto.mypage;

import lombok.Data;

@Data
public class ProposalSummaryDTO {
	
	private Long proposalId;
    private String title;
    private String senderCompanyName;
    private String receiverCompanyName;
    private String createdAt;
    private String contentPreview;
    private String type;
}
