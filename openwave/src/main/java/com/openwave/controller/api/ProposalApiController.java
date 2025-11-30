package com.openwave.controller.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.member.SessionUserDTO;
import com.openwave.dto.proposal.ProposalCreateRequest;
import com.openwave.dto.proposal.ProposalListItemDTO;
import com.openwave.service.ProposalService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/proposal")
@Log4j2
public class ProposalApiController {

    private final ProposalService proposalService;

    @PostMapping("/create")
    public ResponseEntity<?> createProposal(
            @ModelAttribute ProposalCreateRequest request,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) {
        try {
            Long id = proposalService.createProposal(request, file);
            return ResponseEntity.ok(id);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("fail");
        }
    }
    
    @GetMapping("/list/data")
    public ResponseEntity<?> getProposalList(HttpSession session) {

        SessionUserDTO user = (SessionUserDTO) session.getAttribute("loginUser");

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("로그인이 필요합니다.");
        }

        Long memberId = user.getMemberId();

        log.info("[ProposalList] 조회 요청 - memberId={}", memberId);

        try {
            List<ProposalListItemDTO> list = proposalService.getProposalList(memberId);
            return ResponseEntity.ok(list);

        } catch (Exception e) {
            log.error("[ProposalList] 오류 발생: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("제안 목록 조회 오류");
        }
    }
    
    
}
