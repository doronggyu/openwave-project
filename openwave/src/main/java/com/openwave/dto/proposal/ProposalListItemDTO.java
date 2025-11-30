package com.openwave.dto.proposal;

import lombok.Data;

@Data
public class ProposalListItemDTO {

	private Long proposalId;
    private String title;
    private String senderCompanyName;
    private String receiverCompanyName;
    private String createdAt;
    private String contentPreview;
    private String type;
}
