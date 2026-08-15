package br.com.f1data.F1_DeepDive;

import br.com.f1data.F1_DeepDive.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class F1DeepDiveApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(F1DeepDiveApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.classificacao();
		}
	}



