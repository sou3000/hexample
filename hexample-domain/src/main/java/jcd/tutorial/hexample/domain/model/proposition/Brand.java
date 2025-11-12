package jcd.tutorial.hexample.domain.model.proposition;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Brand {

    private String id;
    private String name;
    private String code;


}
