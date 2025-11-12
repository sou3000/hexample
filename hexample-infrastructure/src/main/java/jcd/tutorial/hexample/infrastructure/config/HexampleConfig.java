package jcd.tutorial.hexample.infrastructure.config;

import jcd.tutorial.hexample.application.port.in.ProposalUseCases;
import jcd.tutorial.hexample.application.port.in.service.ProposalService;
import jcd.tutorial.hexample.application.port.out.http.DemeterClient;
import jcd.tutorial.hexample.application.port.out.persistence.BrandRepository;
import jcd.tutorial.hexample.application.port.out.persistence.ProposalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HexampleConfig {

    @Autowired
    private ProposalRepository proposalRepository;

    @Autowired
    private BrandRepository brandRepository;

    @Autowired
    private DemeterClient demeterClient;

    @Bean
    public ProposalUseCases proposalService() {
        return new ProposalService(proposalRepository, brandRepository, demeterClient);
    }
}
