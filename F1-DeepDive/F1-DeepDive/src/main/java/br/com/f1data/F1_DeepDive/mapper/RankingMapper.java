package br.com.f1data.F1_DeepDive.mapper;

import br.com.f1data.F1_DeepDive.domain.Constructor;
import br.com.f1data.F1_DeepDive.domain.Driver;
import br.com.f1data.F1_DeepDive.domain.Ranking;
import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;

import java.util.List;

public class RankingMapper {
    private DriverMapper dmapper = new DriverMapper();
    private ConstructorMapper cmapper = new ConstructorMapper();

    public Ranking toDomain(DriverStandingsDto dto){
        Driver driver = dmapper.toDomain(dto.driver());
        Constructor constructor = cmapper.toDomain(dto.constructor().get(0));

        return new Ranking(dto.points(), dto.wins(), dto.position(),driver, constructor);
    }

    public List<Ranking> toDomainList (List<DriverStandingsDto> listaPilotos) {
        RankingMapper mapper = new RankingMapper();
        return listaPilotos.stream()
                .map(p -> mapper.toDomain(p))
                .toList();
    }
}
