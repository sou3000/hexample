package jcd.tutorial.hexample.application.port.in;

import jcd.tutorial.hexample.domain.model.edition.EditionResource;

public interface EditionUseCases {

    EditionResource createEditionResource(String name, String code);
    EditionResource getEditionResourceByCode(String code);
}
