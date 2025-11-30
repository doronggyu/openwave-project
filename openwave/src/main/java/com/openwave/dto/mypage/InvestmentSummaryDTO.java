package com.openwave.dto.mypage;

import lombok.Data;

@Data
public class InvestmentSummaryDTO {

    private Long investmentId;
    private String title;
    private String startupCompanyName;
    private String investorCompanyName;
    private Long finalAmount;
    private String finalRound;
    private String confirmedAt;
    private String type; // SENT / RECEIVED
}
