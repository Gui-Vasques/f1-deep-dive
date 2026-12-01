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
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "f1.console.enabled=false",
        "spring.datasource.url=jdbc:h2:mem:f1persistence;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class ChampionshipPersistenceServiceTests {
    @Autowired
    private ChampionshipPersistenceService persistenceService;

    @Autowired
    private ChampionshipRepository championshipRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private ConstructorRepository constructorRepository;

    @Test
    @Transactional
    void savesSeasonsAndReusesDriversAndConstructors() {
        persistenceService.salvar(createChampionship(2024, "25"));
        persistenceService.salvar(createChampionship(2025, "30"));

        assertThat(championshipRepository.count()).isEqualTo(2);
        assertThat(driverRepository.count()).isEqualTo(1);
        assertThat(constructorRepository.count()).isEqualTo(1);

        Championship savedChampionship = championshipRepository.findById(2024).orElseThrow();
        assertThat(savedChampionship.getRankings()).hasSize(1);
        assertThat(savedChampionship.getRaces()).hasSize(1);
        assertThat(savedChampionship.getRaces().get(0).getResults()).hasSize(1);
        Race savedRace = savedChampionship.getRaces().get(0);
        assertThat(savedRace.getResults().get(0).getRace().getId()).isEqualTo(savedRace.getId());
    }

    private Championship createChampionship(int season, String points) {
        Driver driver = new Driver("max-verstappen", 1, "Max Verstappen", "Dutch");
        Constructor constructor = new Constructor("red-bull", "Red Bull", "Austrian");
        Ranking ranking = new Ranking(new BigDecimal(points), 1, 1, driver, constructor);
        Result result = new Result(new BigDecimal(points), 1, driver, constructor);
        Race race = new Race(
                season, "Test Grand Prix", 1, "Test City", "Test Country",
                null, null, null, null, null, List.of(result));

        return new Championship(season, List.of(ranking), List.of(race));
    }
}
