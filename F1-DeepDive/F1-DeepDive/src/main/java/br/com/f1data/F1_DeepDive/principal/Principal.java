package br.com.f1data.F1_DeepDive.principal;

import br.com.f1data.F1_DeepDive.domain.Championship;
import br.com.f1data.F1_DeepDive.domain.Race;
import br.com.f1data.F1_DeepDive.domain.Ranking;
import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;
import br.com.f1data.F1_DeepDive.dto.RacesDto;
import br.com.f1data.F1_DeepDive.dto.ResponseF1Dto;
import br.com.f1data.F1_DeepDive.dto.ResultsDto;
import br.com.f1data.F1_DeepDive.mapper.RaceMapper;
import br.com.f1data.F1_DeepDive.mapper.RankingMapper;
import br.com.f1data.F1_DeepDive.service.ChampionshipPersistenceService;
import br.com.f1data.F1_DeepDive.service.ConsumoApi;
import br.com.f1data.F1_DeepDive.service.ConverteDados;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Component
public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private ConverteDados converteDados = new ConverteDados();
    private final ChampionshipPersistenceService championshipPersistenceService;

    public Principal(ChampionshipPersistenceService championshipPersistenceService) {
        this.championshipPersistenceService = championshipPersistenceService;
    }

    private final String URL_BASE = "https://api.jolpi.ca/ergast/f1/";

    private final String ENDPOINT_STANDINGS = "/driverstandings/";
    private final String ENDPOINT_RACES = "/races/";
    private final String ENDPOINT_RESULTS = "/results/";
    private final int API_PAGE_LIMIT = 100;


    public void classificacao() {
        System.out.println("Qual o ano da classificação?");
        var ano = scanner.nextLine();

        List<DriverStandingsDto> listaPilotos = obterClassificacaoCompleta(ano);
        List<RacesDto> racesDto = obterResultadosCompletos(ano);

        RankingMapper mapper = new RankingMapper();
        List<Ranking> rankings = mapper.toDomainList(listaPilotos);

        RaceMapper raceMapper = new RaceMapper();
        List<Race> races = raceMapper.toDomainList(racesDto);

        Championship championship = new Championship(Integer.valueOf(ano), rankings, races);
        championshipPersistenceService.salvar(championship);
        System.out.println("Temporada salva no banco de dados.");
        championship.exibirRanking();
    }

    private List<DriverStandingsDto> obterClassificacaoCompleta(String ano) {
        List<DriverStandingsDto> pilotos = new ArrayList<>();
        int offset = 0;
        int total;

        do {
            ResponseF1Dto response = obterPagina(ano, ENDPOINT_STANDINGS, offset);
            List<DriverStandingsDto> pilotosPagina = response.mrData()
                    .standingsTable()
                    .standingsLists().get(0)
                    .driverStandings();
            total = response.mrData().total();

            if (pilotosPagina.isEmpty() && offset < total) {
                throw new IllegalStateException("A API não retornou pilotos para o offset " + offset);
            }

            pilotos.addAll(pilotosPagina);
            offset += pilotosPagina.size();
        } while (offset < total);

        return pilotos;
    }

    private List<RacesDto> obterResultadosCompletos(String ano) {
        Map<Integer, RacesDto> corridasPorRound = new LinkedHashMap<>();
        int offset = 0;
        int total;

        do {
            ResponseF1Dto response = obterPagina(ano, ENDPOINT_RESULTS, offset);
            List<RacesDto> corridasPagina = response.mrData().raceTable().races();
            total = response.mrData().total();
            int resultadosRecebidos = 0;

            for (RacesDto corrida : corridasPagina) {
                List<ResultsDto> resultados = corrida.results() == null ? List.of() : corrida.results();
                resultadosRecebidos += resultados.size();
                RacesDto corridaExistente = corridasPorRound.get(corrida.round());

                if (corridaExistente == null) {
                    corridasPorRound.put(corrida.round(), corrida);
                } else {
                    List<ResultsDto> resultadosCombinados = new ArrayList<>(
                            corridaExistente.results() == null ? List.of() : corridaExistente.results());
                    resultadosCombinados.addAll(resultados);
                    corridasPorRound.put(corrida.round(), new RacesDto(
                            corridaExistente.season(),
                            corridaExistente.round(),
                            corridaExistente.raceName(),
                            corridaExistente.date(),
                            corridaExistente.time(),
                            corridaExistente.circuit(),
                            corridaExistente.firstPractice(),
                            corridaExistente.secondPractice(),
                            corridaExistente.thirdPractice(),
                            corridaExistente.qualifying(),
                            resultadosCombinados
                    ));
                }
            }

            if (resultadosRecebidos == 0 && offset < total) {
                throw new IllegalStateException("A API não retornou resultados para o offset " + offset);
            }

            offset += resultadosRecebidos;
        } while (offset < total);

        List<RacesDto> calendario = obterCalendarioCompleto(ano);
        return calendario.stream()
                .map(corrida -> {
                    RacesDto corridaComResultados = corridasPorRound.get(corrida.round());
                    return new RacesDto(
                            corrida.season(),
                            corrida.round(),
                            corrida.raceName(),
                            corrida.date(),
                            corrida.time(),
                            corrida.circuit(),
                            corrida.firstPractice(),
                            corrida.secondPractice(),
                            corrida.thirdPractice(),
                            corrida.qualifying(),
                            corridaComResultados == null ? List.of() : corridaComResultados.results()
                    );
                })
                .toList();
    }

    private List<RacesDto> obterCalendarioCompleto(String ano) {
        List<RacesDto> corridas = new ArrayList<>();
        int offset = 0;
        int total;

        do {
            ResponseF1Dto response = obterPagina(ano, ENDPOINT_RACES, offset);
            List<RacesDto> corridasPagina = response.mrData().raceTable().races();
            total = response.mrData().total();

            if (corridasPagina.isEmpty() && offset < total) {
                throw new IllegalStateException("A API não retornou corridas para o offset " + offset);
            }

            corridas.addAll(corridasPagina);
            offset += corridasPagina.size();
        } while (offset < total);

        return corridas;
    }

    private ResponseF1Dto obterPagina(String ano, String endpoint, int offset) {
        String endereco = URL_BASE + ano + endpoint
                + "?limit=" + API_PAGE_LIMIT
                + "&offset=" + offset;
        String json = consumoApi.obterDados(endereco);
        return converteDados.converterDados(json, ResponseF1Dto.class);
    }

    public void races(){
        System.out.println("Qual o ano da temporada?");
        var ano = scanner.nextLine();
        System.out.println();

        var json = consumoApi.obterDados(URL_BASE + ano + ENDPOINT_RACES);
        ResponseF1Dto response = converteDados.converterDados(json, ResponseF1Dto.class);

        List<RacesDto> listaCorridas = response.mrData()
                .raceTable()
                .races();

        RaceMapper mapper = new RaceMapper();
        List<Race> corridas = mapper.toDomainList(listaCorridas);

        System.out.println("Corridas da temporada de " + ano + System.lineSeparator());
        corridas.forEach(System.out::println);
    }


    public void results() {
        System.out.println("Ano: ");
        var ano = scanner.nextLine();

        List<RacesDto> races = obterResultadosCompletos(ano);

    }
}
