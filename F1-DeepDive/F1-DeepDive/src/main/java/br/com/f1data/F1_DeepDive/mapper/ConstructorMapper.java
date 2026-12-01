package br.com.f1data.F1_DeepDive.mapper;

import br.com.f1data.F1_DeepDive.domain.Constructor;
import br.com.f1data.F1_DeepDive.dto.ConstructorDto;

public class ConstructorMapper {
    public Constructor toDomain (ConstructorDto dto) {
        return new Constructor(dto.constructorId(), dto.name(), dto.nationality());
    }
}
