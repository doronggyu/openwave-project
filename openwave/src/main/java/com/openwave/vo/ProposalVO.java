package com.openwave.vo;

import lombok.Data;

@Data
public class ProposalVO {
    private Long proposalId;
    private Long senderCompanyId;
    private Long receiverCompanyId;
    private String title;
    private String content;
    private Long fileId;
    private String createdAt;
}
