package com.openwave.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/openwave/proposal")
public class ProposalViewController {

	@GetMapping("/write/{receiverCompanyId}")
    public String showProposalWritePage(
            @PathVariable Long receiverCompanyId
    ) {
        // 페이지 이동만 수행
        return "proposal/proposal-write";
    }
	
	@GetMapping("/list")
    public String showProposalListPage() {
        // 페이지 이동만 수행
        return "proposal/proposal-list";
    }
}