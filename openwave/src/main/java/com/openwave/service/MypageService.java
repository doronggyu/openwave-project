package com.openwave.service;

import com.openwave.dto.mypage.MypageResponseDTO;

public interface MypageService {

	public MypageResponseDTO getMypageData(Long memberId);
}
