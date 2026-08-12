package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties (ignoreUnknown = true)
public record DriverDto(
        @JsonAlias("driverId") String driverId,
        @JsonAlias("permanentNumber") Integer permanentNumber,
        @JsonAlias("givenName") String givenName,
        @JsonAlias("familyName") String familyName,
        @JsonAlias("nationality") String nationality) {
}
