package com.openwave.dto.company;

import java.sql.Date;
import lombok.Data;

@Data
public class CompanyDTO {
    private Long companyId;
    private Long memberId;
    private String companyName;
    private String homepage;
    private String shortIntro;
    private String description;
    private String companyType;
    private String region;
    private String businessNumber;
    private Date establishedAt;
    private Date createdAt;
    private Date updatedAt;
    private Long logoFileId;
    private Long coverFileId;
}
