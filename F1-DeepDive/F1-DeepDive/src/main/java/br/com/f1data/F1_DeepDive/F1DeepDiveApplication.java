package br.com.f1data.F1_DeepDive;

import br.com.f1data.F1_DeepDive.dto.DriverStandingsDto;
import br.com.f1data.F1_DeepDive.dto.ResponseF1Dto;
import br.com.f1data.F1_DeepDive.service.ConsumoApi;
import br.com.f1data.F1_DeepDive.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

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

		System.out.println("Total de Pilotos: " + totalPilotos + " Temporada: " + temporadaAtual);
		listaPilotos.forEach(p -> System.out.println(p.driver().givenName() + " " + p.driver().familyName() + " - " + p.points() + " pontos"));

		}
	}


