package br.com.f1data.F1_DeepDive.service;

import br.com.f1data.F1_DeepDive.domain.Championship;
import br.com.f1data.F1_DeepDive.domain.Constructor;
import br.com.f1data.F1_DeepDive.domain.Driver;
import br.com.f1data.F1_DeepDive.domain.Race;
import br.com.f1data.F1_DeepDive.domain.Ranking;
import br.com.f1data.F1_DeepDive.domain.Result;
import br.com.f1data.F1_DeepDive.repository.ChampionshipRepository;
import br.com.f1data.F1_DeepDive.repository.ConstructorRepository;
import br.com.f1data.F1_DeepDive.repository.DriverRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class ChampionshipPersistenceService {
    private final ChampionshipRepository championshipRepository;
    private final DriverRepository driverRepository;
    private final ConstructorRepository constructorRepository;

    public ChampionshipPersistenceService(
            ChampionshipRepository championshipRepository,
            DriverRepository driverRepository,
            ConstructorRepository constructorRepository) {
        this.championshipRepository = championshipRepository;
        this.driverRepository = driverRepository;
        this.constructorRepository = constructorRepository;
    }

    @Transactional
    public Championship salvar(Championship championship) {
        Map<String, Driver> driversByExternalId = new HashMap<>();
        Map<String, Constructor> constructorsByExternalId = new HashMap<>();

        for (Ranking ranking : championship.getRankings()) {
            ranking.setDriver(resolveDriver(ranking.getDriver(), driversByExternalId));
            ranking.setConstructor(resolveConstructor(ranking.getConstructor(), constructorsByExternalId));
        }

        for (Race race : championship.getRaces()) {
            for (Result result : race.getResults()) {
                result.setDriver(resolveDriver(result.getDriver(), driversByExternalId));
                result.setConstructor(resolveConstructor(result.getConstructor(), constructorsByExternalId));
                result.setRace(race);
            }
        }

        return championshipRepository.save(championship);
    }

    private Driver resolveDriver(Driver incoming, Map<String, Driver> cache) {
        String externalId = requireExternalId(incoming.getExternalId(), "piloto");
        return cache.computeIfAbsent(externalId, id -> {
            Driver driver = driverRepository.findByExternalId(id).orElse(incoming);
            if (driver != incoming) {
                if (incoming.getNumber() != null) {
                    driver.setNumero(incoming.getNumber());
                }
                if (incoming.getName() != null && !incoming.getName().isBlank()) {
                    driver.setName(incoming.getName());
                }
                if (incoming.getNationality() != null && !incoming.getNationality().isBlank()) {
                    driver.setNationality(incoming.getNationality());
                }
            }
            return driverRepository.save(driver);
        });
    }

    private Constructor resolveConstructor(Constructor incoming, Map<String, Constructor> cache) {
        String externalId = requireExternalId(incoming.getExternalId(), "construtor");
        return cache.computeIfAbsent(externalId, id -> {
            Constructor constructor = constructorRepository.findByExternalId(id).orElse(incoming);
            if (constructor != incoming) {
                if (incoming.getName() != null && !incoming.getName().isBlank()) {
                    constructor.setName(incoming.getName());
                }
                if (incoming.getNationality() != null && !incoming.getNationality().isBlank()) {
                    constructor.setNationality(incoming.getNationality());
                }
            }
            return constructorRepository.save(constructor);
        });
    }

    private String requireExternalId(String externalId, String entityName) {
        if (externalId == null || externalId.isBlank()) {
            throw new IllegalArgumentException("A API não informou o identificador do " + entityName + ".");
        }
        return externalId;
    }
}
