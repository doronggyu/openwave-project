package com.openwave.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.proposal.ProposalCreateRequest;
import com.openwave.dto.proposal.ProposalListItemDTO;
import com.openwave.mapper.ProposalMapper;
import com.openwave.vo.ProposalVO;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class ProposalServiceImpl implements ProposalService {

    private final ProposalMapper proposalMapper;
    private final FileService fileService;

    public Long createProposal(ProposalCreateRequest req, MultipartFile file) throws Exception {

        Long fileId = fileService.saveFile(file);

        ProposalVO proposal = new ProposalVO();
        proposal.setSenderCompanyId(req.getSenderCompanyId());
        proposal.setReceiverCompanyId(req.getReceiverCompanyId());
        proposal.setTitle(req.getTitle());
        proposal.setContent(req.getContent());
        proposal.setFileId(fileId);

        proposalMapper.insertProposal(proposal);

        return proposal.getProposalId();
    }
    
    @Override
    public List<ProposalListItemDTO> getProposalList(Long memberId) {

        try {
            log.info("제안 목록 조회 서비스 호출: memberId={}", memberId);
            return proposalMapper.findProposalList(memberId);

        } catch (Exception e) {
            log.error("제안 목록 조회 중 오류 발생: {}", e.getMessage(), e);
            return List.of();   // 빈 리스트 반환
        }
    }
}
