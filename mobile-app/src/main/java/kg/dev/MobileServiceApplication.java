package kg.dev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;


@SpringBootApplication
@EnableJpaAuditing
public class MobileServiceApplication
{
    public static void main(String[] args) {
        SpringApplication.run(MobileServiceApplication.class, args);
    }
}
