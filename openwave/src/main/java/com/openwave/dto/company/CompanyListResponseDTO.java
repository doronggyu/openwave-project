package com.openwave.dto.company;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CompanyListResponseDTO {
    private List<CompanyListItemDTO> list;
    private int page;
    private int size;
    private int totalCount;
}