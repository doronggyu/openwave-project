package com.openwave.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.openwave.dto.proposal.ProposalListItemDTO;
import com.openwave.vo.ProposalVO;

@Mapper
public interface ProposalMapper {

    int insertProposal(ProposalVO proposal);

    ProposalVO findById(Long proposalId);
    
    List<ProposalListItemDTO> findProposalList(Long myCompanyId);
}
