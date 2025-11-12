package jcd.tutorial.hexample.application.port.in;

import jcd.tutorial.hexample.domain.dto.CreateProposalCommand;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;

import java.util.List;

public interface ProposalUseCases {

    Proposal createProposal(CreateProposalCommand command);
    Proposal getProposalByCode(String proposalId);
    List<Proposal> getAllProposals();
}
