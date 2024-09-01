package kg.dev.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfigurationSourceImpl implements CorsConfigurationSource {
    @Override
    public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.setAllowedHeaders(List.of("Authorization", "Cache-Control", "Content-Type"));
        corsConfiguration.setAllowedOriginPatterns(List.of("https://factorings.vercel.app", "http://factorings.vercel.app", "https://factorings.vercel.app:*", "https://localhost",
                "http://localhost",
                "https://localhost:*",
                "http://localhost:*",
                "https://127.0.0.1",
                "http://127.0.0.1",
                "https://127.0.0.1:*",
                "http://127.0.0.1:*",
                "https://factoring-dev.com",
                "http://factoring-dev.com",
                "https://factoring-dev.com:*",
                "http://factoring-dev.com:*"
                ));
        corsConfiguration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PUT", "OPTIONS", "PATCH", "DELETE"));
        corsConfiguration.setAllowCredentials(true);
        corsConfiguration.setExposedHeaders(List.of("Authorization", "Access-Control-Allow-Origin", "Access-Control-Allow-Credentials"));

        return corsConfiguration;
    }
}
