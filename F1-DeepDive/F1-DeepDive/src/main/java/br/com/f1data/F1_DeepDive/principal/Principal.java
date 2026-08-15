package br.com.f1data.F1_DeepDive.principal;

import br.com.f1data.F1_DeepDive.domain.Championship;
import br.com.f1data.F1_DeepDive.domain.Ranking;
import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;
import br.com.f1data.F1_DeepDive.dto.ResponseF1Dto;
import br.com.f1data.F1_DeepDive.mapper.RankingMapper;
import br.com.f1data.F1_DeepDive.service.ConsumoApi;
import br.com.f1data.F1_DeepDive.service.ConverteDados;

import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private ConverteDados converteDados = new ConverteDados();

    private final String ENDERECO = "https://api.jolpi.ca/ergast/f1/";
    private final String ENDERECO2 = "/driverstandings/";

    public void classificacao() {
        System.out.println("Qual o ano da classificação?");
        var ano = scanner.nextLine();
        System.out.println();

        var json = consumoApi.obterDados(ENDERECO + ano + ENDERECO2);
        ResponseF1Dto response = converteDados.converterDados(json, ResponseF1Dto.class);

        Integer season = response
                .mrData()
                .standingsTable()
                .standingsLists().get(0)
                .season();

        List<DriverStandingsDto> listaPilotos = response
                .mrData()
                .standingsTable()
                .standingsLists().get(0)
                .driverStandings();

        RankingMapper mapper = new RankingMapper();
        List<Ranking> rankings = mapper.rankingList(listaPilotos);

        Championship championship = new Championship(season, rankings);
        championship.exibirRanking();
        championship.top3Ranking();
    }
}
