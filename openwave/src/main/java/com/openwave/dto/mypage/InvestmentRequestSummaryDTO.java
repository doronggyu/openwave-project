package com.openwave.dto.mypage;

import lombok.Data;

@Data
public class InvestmentRequestSummaryDTO {

	private Long requestId;
    private String title;
    private String senderCompanyName;
    private String receiverCompanyName;
    private String state;
    private String round;
    private Long amount;
    private String createdAt;
    private String contentPreview;
    private String type;
}
