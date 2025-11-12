package jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal;

import jcd.tutorial.hexample.application.port.out.persistence.ProposalRepository;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;
import jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal.entity.ProposalEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaProposalRepository implements ProposalRepository {

    private final JpaSpringDataProposalRepository jpaSpringDataProposalRepository;

    @Override
    public Proposal save(Proposal proposal) {
        return jpaSpringDataProposalRepository.save(ProposalEntity.from(proposal)).toDomain();
    }

    @Override
    public Proposal findByName(String name) {
        return jpaSpringDataProposalRepository.findByName(name)
                .map(ProposalEntity::toDomain)
                .orElse(null);
    }

    @Override
    public Proposal findByCode(String code) {
        return jpaSpringDataProposalRepository.findByCode(code)
                .map(ProposalEntity::toDomain)
                .orElse(null);
    }

    @Override
    public List<Proposal> findAll() {
        return jpaSpringDataProposalRepository.findAll().stream()
                .map(ProposalEntity::toDomain)
                .toList();
    }
}
