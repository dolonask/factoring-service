package kg.dev.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Factoring Mobile Application")
                        .version("1.0")
                        .description("Mobile application endpoints")
                        .contact(new Contact().name("Factoring").email("factoring@gmail.com"))
                        .license(new License().name("Factoring License").url("http://your-license-url.com")));
    }
}