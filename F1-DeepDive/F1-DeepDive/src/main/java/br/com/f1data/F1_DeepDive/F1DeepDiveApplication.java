package br.com.f1data.F1_DeepDive;

import br.com.f1data.F1_DeepDive.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class F1DeepDiveApplication {
	public static void main(String[] args) {
		SpringApplication.run(F1DeepDiveApplication.class, args);
	}

	@Bean
	@ConditionalOnProperty(prefix = "f1.console", name = "enabled", havingValue = "true", matchIfMissing = true)
	CommandLineRunner executarConsulta(Principal principal) {
		return args -> principal.classificacao();
	}
}
