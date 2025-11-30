package com.openwave.vo;

import lombok.Data;

@Data
public class MemberVO {

	private Long memberId;
    private String username;
    private String passwordHash;
    private String name;
    private String email;
    private String phone;
    private String role; 
}
