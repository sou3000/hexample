package jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal.entity;

import jakarta.persistence.*;
import jcd.tutorial.hexample.domain.dto.CreateProposalCommand;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "proposals")
public class ProposalEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String code;

    @OneToOne(cascade = CascadeType.ALL)
    private BrandEntity brandAdvertiser;


    public static ProposalEntity from(Proposal proposal) {
        return new ProposalEntity(
                proposal.getId(),
                proposal.getName(),
                proposal.getCode(),
                BrandEntity.from(proposal.getBrandAdvertiser())
        );
    }

    public Proposal toDomain() {
        return Proposal.builder()
                .id(this.id)
                .name(this.name)
                .code(this.code)
                .brandAdvertiser(BrandEntity.toDomain(this.brandAdvertiser))
                .build();
    }
}
