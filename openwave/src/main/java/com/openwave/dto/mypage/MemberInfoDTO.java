package com.openwave.dto.mypage;

import lombok.Data;

@Data
public class MemberInfoDTO {

	private Long memberId;
    private String username;
    private String name;
    private String email;
    private String phone;
    private String role;
    private String createdAt;
}
