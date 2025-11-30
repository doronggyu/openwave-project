package com.openwave.dto.company;

import lombok.Data;

@Data
public class FieldTagDTO {
    private Long tagId;
    private Long parentId;
    private String tagName;
    private int tagLevel;
    private int sortOrder;
    private boolean isActive;
}
