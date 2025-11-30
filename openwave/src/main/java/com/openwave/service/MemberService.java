package com.openwave.service;

import com.openwave.dto.member.SessionUserDTO;
import com.openwave.dto.member.SignupRequestDTO;

public interface MemberService {

	public boolean checkUsername(String username);
	public boolean registerMember(SignupRequestDTO dto);
	public SessionUserDTO login(String username, String rawPassword);
	
}
