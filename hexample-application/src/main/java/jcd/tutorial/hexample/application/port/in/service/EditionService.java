package jcd.tutorial.hexample.application.port.in.service;

import jcd.tutorial.hexample.application.port.in.EditionUseCases;
import jcd.tutorial.hexample.application.port.out.persistence.EditionRepository;
import jcd.tutorial.hexample.domain.model.edition.EditionResource;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EditionService implements EditionUseCases {

    private final EditionRepository editionRepository;

    @Override
    public EditionResource createEditionResource(String name, String code) {
        return editionRepository.save(new EditionResource(name, code));
    }

    @Override
    public EditionResource getEditionResourceByCode(String code) {
        return editionRepository.findByCode(code);
    }
}
