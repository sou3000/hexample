package jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jcd.tutorial.hexample.domain.model.proposition.Brand;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "brands")
public class BrandEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String code;

    public static BrandEntity from(Brand brandAdvertiser) {
        return new BrandEntity(
                brandAdvertiser.getId(),
                brandAdvertiser.getName(),
                brandAdvertiser.getCode()
        );
    }

    public static Brand toDomain(BrandEntity brandAdvertiser) {
        return Brand.builder()
                .id(brandAdvertiser.getId())
                .name(brandAdvertiser.getName())
                .code(brandAdvertiser.getCode())
                .build();
    }
}
