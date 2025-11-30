package com.openwave.dto.company;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InvestmentDTO {

    private Long investmentId;
    private Long finalAmount;
    private String finalRound;
    private LocalDateTime confirmedAt;
    private String investorName;
}
