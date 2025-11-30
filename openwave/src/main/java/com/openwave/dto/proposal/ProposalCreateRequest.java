package com.openwave.dto.proposal;

import lombok.Data;

@Data
public class ProposalCreateRequest {
    private Long senderCompanyId;
    private Long receiverCompanyId;
    private String title;
    private String content;
}
