package jcd.tutorial.hexample.application.port.in.service;

import jcd.tutorial.hexample.application.port.in.ProposalUseCases;
import jcd.tutorial.hexample.application.port.out.http.DemeterClient;
import jcd.tutorial.hexample.application.port.out.persistence.BrandRepository;
import jcd.tutorial.hexample.application.port.out.persistence.ProposalRepository;
import jcd.tutorial.hexample.domain.dto.CreateProposalCommand;
import jcd.tutorial.hexample.domain.model.proposition.Brand;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ProposalService implements ProposalUseCases {

    private final ProposalRepository proposalRepository;
    private final BrandRepository brandRepository;
    private final DemeterClient demeterClient;

    @Override
    public Proposal createProposal(CreateProposalCommand command) {
        Brand brand = Brand.builder()
                .name("Default Brand")
                .code("BRAND-001")
                .build();
        Proposal proposal = Proposal.builder()
                .name(command.title())
                .code("PROP-" + System.currentTimeMillis())
                .brandAdvertiser(brand)
                .build();
        return proposalRepository.save(proposal);
    }

    @Override
    public Proposal getProposalByCode(String code) {
        return proposalRepository.findByCode(code);
    }

    @Override
    public List<Proposal> getAllProposals() {
        return proposalRepository.findAll();
    }
}
