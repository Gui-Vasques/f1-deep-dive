package br.com.f1data.F1_DeepDive;

import br.com.f1data.F1_DeepDive.domain.Constructor;
import br.com.f1data.F1_DeepDive.domain.Ranking;
import br.com.f1data.F1_DeepDive.dto.ConstructorDto;
import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;
import br.com.f1data.F1_DeepDive.dto.ResponseF1Dto;
import br.com.f1data.F1_DeepDive.mapper.ConstructorMapper;
import br.com.f1data.F1_DeepDive.mapper.DriverMapper;
import br.com.f1data.F1_DeepDive.mapper.RankingMapper;
import br.com.f1data.F1_DeepDive.service.ConsumoApi;
import br.com.f1data.F1_DeepDive.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import br.com.f1data.F1_DeepDive.domain.Driver;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
public class F1DeepDiveApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(F1DeepDiveApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoApi consumoapi = new ConsumoApi();
		ConverteDados conversor = new ConverteDados();

		var json = consumoapi.obterDados("https://api.jolpi.ca/ergast/f1/2026/driverstandings/");
		ResponseF1Dto response = conversor.converterDados(json, ResponseF1Dto.class);

		Integer totalPilotos = response.mrData().total();
		Integer temporadaAtual= response
				.mrData()
				.standingsTable()
				.standingsLists().get(0)
				.season();

		List<DriverStandingsDto> listaPilotos = response.mrData()
				.standingsTable()
				.standingsLists().get(0)
				.driverStandings();


		List<Ranking> rankings = new ArrayList();

		for (DriverStandingsDto d : listaPilotos) {
			RankingMapper mapper = new RankingMapper();
			Ranking driver = mapper.toDomain(d);
			rankings.add(driver);
		}

		List<Ranking> top3 = rankings.stream().limit(3).toList();
		top3.forEach(System.out::println);

		List<ConstructorDto> listaConstrutores = response.mrData()
				.standingsTable()
				.standingsLists().get(0)
				.driverStandings().stream()
				.flatMap(ds -> ds.constructor().stream()).distinct().toList();

		List<Constructor> constructors = new ArrayList();

		for (ConstructorDto c : listaConstrutores) {
			ConstructorMapper mapper = new ConstructorMapper();
			Constructor constructor = mapper.toDomain(c);
			constructors.add(constructor);
		}

		constructors.forEach(System.out::println);


		}
	}


