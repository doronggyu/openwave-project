package com.openwave.dto.company;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CompanyNameResponse {
    private Long companyId;
    private String companyName;
}
