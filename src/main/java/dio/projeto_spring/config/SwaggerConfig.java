package dio.projeto_spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiProjetoSpring (){
        return new OpenAPI().info(new Info().title("API para projeto Spring")
        .description("Documentação do meu primeiro projeto entregável de API, em função do bootcamp GFT Start #7")
        .version("1.0.0"));
    }
}
