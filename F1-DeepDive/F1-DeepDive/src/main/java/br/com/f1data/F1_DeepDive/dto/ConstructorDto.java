package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ConstructorDto(
        @JsonAlias("constructorId") String constructorId,
        @JsonAlias("name") String name,
        @JsonAlias("nationality") String nationality
) {
}
