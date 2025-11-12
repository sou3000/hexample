package jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal;

import jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal.entity.ProposalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaSpringDataProposalRepository extends JpaRepository<ProposalEntity, Long> {

    Optional<ProposalEntity> findByName(String name);

    Optional<ProposalEntity> findByCode(String code);
}
