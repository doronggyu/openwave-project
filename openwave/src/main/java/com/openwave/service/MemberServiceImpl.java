package com.openwave.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.openwave.dto.member.SessionUserDTO;
import com.openwave.dto.member.SignupRequestDTO;
import com.openwave.mapper.MemberMapper;
import com.openwave.vo.MemberVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class MemberServiceImpl implements MemberService{
	
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	public boolean checkUsername(String username) {
		
		log.info("아이디 중복확인 서비스 동작");
		return memberMapper.existsByUsername(username) == 0;
	}
	
	@Override
	public boolean registerMember(SignupRequestDTO dto) {
		
		try {
			dto.setPasswordHash(encodePassword(dto.getPassword()));
			
			return memberMapper.insertMember(dto) == 1;
			
		} catch (Exception e) {
			log.error("회원가입중 오류 발생 : {}", e.getMessage(), e);
			return false;
		}
	}
	
	private String encodePassword(String rawPassword) {
		
		return passwordEncoder.encode(rawPassword);
	}
	
	@Override
	public SessionUserDTO login(String username, String rawPassword) {
		
		MemberVO member = memberMapper.findByUsername(username);
		
		if(member == null) {
			return null;
		}
		
		if(!passwordEncoder.matches(rawPassword, member.getPasswordHash())) {
			return null;
		}
		
		return new SessionUserDTO(
			member.getMemberId(),
			member.getUsername(),
			member.getName(),
			member.getRole()				
		);		
	}

}
