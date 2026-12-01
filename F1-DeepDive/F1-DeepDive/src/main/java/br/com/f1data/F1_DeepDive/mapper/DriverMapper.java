package br.com.f1data.F1_DeepDive.mapper;
import br.com.f1data.F1_DeepDive.domain.Driver;
import br.com.f1data.F1_DeepDive.dto.DriverDto;
import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;

public class DriverMapper {
    public Driver toDomain (DriverDto dto) {

        return new Driver(dto.driverId(), dto.permanentNumber(),
                dto.givenName() + " " + dto.familyName(), dto.nationality());

    }
}
