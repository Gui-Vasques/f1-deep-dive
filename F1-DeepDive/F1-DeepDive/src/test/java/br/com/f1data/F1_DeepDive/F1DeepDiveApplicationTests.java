package br.com.f1data.F1_DeepDive;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"f1.console.enabled=false",
		"spring.datasource.url=jdbc:h2:mem:f1deepdive;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.jpa.hibernate.ddl-auto=create-drop"
})
class F1DeepDiveApplicationTests {

	@Test
	void contextLoads() {
	}

}
