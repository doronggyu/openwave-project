package com.openwave.dto.company;

import lombok.Data;

@Data
public class CompanyListItemDTO {

    private Long companyId;
    private String companyName;
    private String homepage;
    private String shortIntro;
    private String region;
    private String companyType;
    
    private Long logoFileId;
    private Long coverFileId;
    
    private String logoUrl;
    private String coverUrl;
}
