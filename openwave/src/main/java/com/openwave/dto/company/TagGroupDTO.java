package com.openwave.dto.company;

import java.util.List;

import lombok.Data;

@Data
public class TagGroupDTO {

    private List<String> domain;
    private List<String> tech;
    private List<String> stage;
}
