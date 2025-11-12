package jcd.tutorial.hexample.application.port.out.persistence;

import jcd.tutorial.hexample.domain.dto.CreateProposalCommand;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;

import java.util.List;

public interface ProposalRepository {

    Proposal save(Proposal proposal);
    Proposal findByName(String name);
    Proposal findByCode(String code);
    List<Proposal> findAll();
}
