package br.com.f1data.F1_DeepDive.mapper;
import br.com.f1data.F1_DeepDive.domain.Driver;
import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;

public class DriverMapper {
    public Driver toDomain (DriverStandingsDto dto) {

        return new Driver(dto.driver().permanentNumber(), dto.driver().givenName() + " " + dto.driver().familyName(), dto.driver().nationality());

    }
}
