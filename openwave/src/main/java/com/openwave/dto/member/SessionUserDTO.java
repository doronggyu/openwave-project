package com.openwave.dto.member;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SessionUserDTO {

	private Long memberId;
	private String username;
	private String name;
	private String role;
}
