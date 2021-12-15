package first;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@EnableAutoConfiguration(exclude = { MongoAutoConfiguration.class })
public class ProjectDefenderApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectDefenderApiApplication.class, args);
	}

}
