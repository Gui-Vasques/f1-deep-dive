package br.com.f1data.F1_DeepDive.mapper;

import br.com.f1data.F1_DeepDive.domain.Race;
import br.com.f1data.F1_DeepDive.domain.Result;
import br.com.f1data.F1_DeepDive.dto.RacesDto;

import java.time.LocalDateTime;
import java.util.List;

public class RaceMapper {

    public Race toDomain(RacesDto dto) {

        LocalDateTime dateTimeRace = parseLocalDateTime(dto.date(), dto.time());

        LocalDateTime dateTimeFp1 = dto.firstPractice() == null
                ? null
                : parseLocalDateTime(dto.firstPractice().date(), dto.firstPractice().time());

        LocalDateTime dateTimeSp2 = dto.secondPractice() == null
                ? null
                : parseLocalDateTime(dto.secondPractice().date(), dto.secondPractice().time());

        LocalDateTime dateTimeTp3 = dto.thirdPractice() == null
                ? null
                : parseLocalDateTime(dto.thirdPractice().date(), dto.thirdPractice().time());

        LocalDateTime dateTimeQualy = dto.qualifying() == null
                ? null
                : parseLocalDateTime(dto.qualifying().date(), dto.qualifying().time());

        ResultMapper mapper = new ResultMapper();
        List<Result> listaResultados = dto.results() == null
                ? List.of()
                : mapper.toDomainList(dto.results());

        return new Race(
                dto.season(),
                dto.raceName(),
                dto.round(),
                dto.circuit().location().locality(),
                dto.circuit().location().country(),
                dateTimeRace,
                dateTimeFp1,
                dateTimeSp2,
                dateTimeTp3,
                dateTimeQualy,
                listaResultados
                );
    }

    public List<Race> toDomainList(List<RacesDto> dto) {
        RaceMapper mapper = new RaceMapper();
        return dto.stream()
                .map(mapper::toDomain)
                .toList();
    }

    private LocalDateTime parseLocalDateTime(String date, String time) {
        if (date == null || date.isBlank()) {
            return null;
        }

        if (time == null || time.isBlank()) {
            return LocalDateTime.parse(date + "T00:00:00");
        }

        String timeLimpo = time.replace("Z", "");
        return LocalDateTime.parse(date + "T" + timeLimpo);
    }


}
