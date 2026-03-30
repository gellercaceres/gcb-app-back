package gcb_app.demo.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI demoOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("GCB App API")
                        .description("Documentacion de endpoints CRUD del sistema GCB")
                        .version("v1")
                        .contact(new Contact()
                                .name("GCB Team")
                                .email("soporte@gcb.local"))
                        .license(new License()
                                .name("Internal Use")
                                .url("https://example.com/internal")));
    }
}
