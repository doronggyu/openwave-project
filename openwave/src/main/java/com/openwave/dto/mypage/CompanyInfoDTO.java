package com.openwave.dto.mypage;

import lombok.Data;

@Data
public class CompanyInfoDTO {

	private Long companyId;
    private String companyName;
    private String homepage;
    private String shortIntro;
    private String companyType;
    private String region;
    private String businessNumber;
    private String establishedAt;
}
