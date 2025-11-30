package com.openwave.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.openwave.dto.member.SignupRequestDTO;
import com.openwave.vo.MemberVO;

@Mapper
public interface MemberMapper {

	int existsByUsername(String username);
	int insertMember(SignupRequestDTO dto);
	MemberVO findByUsername(String username);
}
