package com.openwave.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.proposal.ProposalCreateRequest;
import com.openwave.dto.proposal.ProposalListItemDTO;

public interface ProposalService {

	public Long createProposal(ProposalCreateRequest req, MultipartFile file) throws Exception;
	
	 public List<ProposalListItemDTO> getProposalList(Long memberId);
}
