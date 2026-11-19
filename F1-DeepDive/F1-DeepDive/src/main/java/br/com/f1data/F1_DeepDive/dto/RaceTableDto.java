package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RaceTableDto(
        @JsonAlias("season") Integer season,
        @JsonAlias("Races") List<RacesDto> races
) {
}
