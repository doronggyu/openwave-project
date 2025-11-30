package com.openwave.dto.company;

import java.util.List;

import lombok.Data;

@Data
public class CompanyDetailResponse {

    private CompanyDTO company;

    private StartupDTO startup;
    private List<ServiceDTO> services;

    private InvestorDTO investor;

    private TagGroupDTO tags;

    private List<InvestmentDTO> investments;
}

