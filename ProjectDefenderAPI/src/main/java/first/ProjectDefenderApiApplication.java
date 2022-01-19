package first;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Project Defender API", version = "1.0", description = "API Documentation"))
public class ProjectDefenderApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectDefenderApiApplication.class, args);
	}

}
