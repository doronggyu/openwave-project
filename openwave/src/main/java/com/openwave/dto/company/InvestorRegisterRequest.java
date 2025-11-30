package com.openwave.dto.company;

import java.util.List;

import lombok.Data;
import java.sql.Date;

@Data
public class InvestorRegisterRequest {
    private String companyName;
    private String homepage;
    private String shortIntro;
    private String description;
    private String region;
    private String businessNumber;
    private Date establishedAt;
    private String scale;     // investor table
    private List<Long> tagIds;
}