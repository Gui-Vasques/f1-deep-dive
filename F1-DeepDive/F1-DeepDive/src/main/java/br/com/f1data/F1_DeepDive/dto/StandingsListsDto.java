package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record StandingsListsDto(
        @JsonAlias("season") Integer season,
        @JsonAlias("DriverStandings") List<DriverStandingsDto> driverStandings
) {
}
