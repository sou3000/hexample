package jcd.tutorial.hexample.infrastructure.adapter.in;

import jcd.tutorial.hexample.application.port.in.ProposalUseCases;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PropositionController {

    private final ProposalUseCases proposalUseCases;

    @GetMapping("/proposals/code/{code}")
    public Proposal getProposal(@PathVariable String code) {
        return proposalUseCases.getProposalByCode(code);
    }
}
