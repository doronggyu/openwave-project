package com.openwave.dto.company;

import lombok.Data;

@Data
public class ServiceDTO {

    private Long serviceId;
    private String serviceName;
    private String serviceDesc;
    private Long serviceImageFileId;
}
