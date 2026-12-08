package lk.chemlab;

import lk.chemlab.config.AppProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
@EnableJpaRepositories(considerNestedRepositories = true)
@EnableAsync
public class ChemLabApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChemLabApplication.class, args);
    }
}
