package com.openwave.dto.member;

import lombok.Data;

@Data
public class SignupRequestDTO {

	private long memberId;
	private String username;
	private String password;
	private String passwordHash;
	private String name;
	private String email;
	private String phone;
	private String birth;
}
