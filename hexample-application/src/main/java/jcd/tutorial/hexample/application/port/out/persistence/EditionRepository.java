package jcd.tutorial.hexample.application.port.out.persistence;

import jcd.tutorial.hexample.domain.model.edition.EditionResource;

public interface EditionRepository {

    EditionResource save(EditionResource editionResource);
    EditionResource findByCode(String code);
    EditionResource findByName(String name);
}
