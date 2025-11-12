package jcd.tutorial.hexample.application.port.out.persistence;

import jcd.tutorial.hexample.domain.model.proposition.Brand;
import jcd.tutorial.hexample.domain.model.proposition.Proposal;

import java.util.List;

public interface BrandRepository {

    Brand save(Brand brand);
    Brand findByName(String name);
    Brand findByCode(String code);
    List<Brand> findAll();
}
