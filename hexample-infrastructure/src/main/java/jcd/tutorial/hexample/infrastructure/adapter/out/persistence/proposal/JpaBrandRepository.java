package jcd.tutorial.hexample.infrastructure.adapter.out.persistence.proposal;

import jcd.tutorial.hexample.application.port.out.persistence.BrandRepository;
import jcd.tutorial.hexample.domain.model.proposition.Brand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaBrandRepository implements BrandRepository {

    @Override
    public Brand save(Brand brand) {
        return null;
    }

    @Override
    public Brand findByName(String name) {
        return null;
    }

    @Override
    public Brand findByCode(String code) {
        return null;
    }

    @Override
    public List<Brand> findAll() {
        return null;
    }
}
