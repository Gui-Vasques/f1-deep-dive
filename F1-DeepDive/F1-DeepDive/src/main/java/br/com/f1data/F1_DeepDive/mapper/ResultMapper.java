package br.com.f1data.F1_DeepDive.mapper;

import br.com.f1data.F1_DeepDive.domain.Result;
import br.com.f1data.F1_DeepDive.dto.RacesDto;
import br.com.f1data.F1_DeepDive.dto.ResultsDto;

import java.util.List;

public class ResultMapper {
    private DriverMapper dMapper = new DriverMapper();
    private ConstructorMapper cMapper = new ConstructorMapper();

    public Result toDomain(ResultsDto result) {
        var driver = dMapper.toDomain(result.driver());
        var constructor = cMapper.toDomain(result.constructor());
        return new Result(result.points(), result.position(), driver, constructor);
    }

    public List<Result> toDomainList (List<ResultsDto> results) {
        ResultMapper rMapper = new ResultMapper();
        return results.stream()
                .map(r -> rMapper.toDomain(r))
                .toList();
    }
}
