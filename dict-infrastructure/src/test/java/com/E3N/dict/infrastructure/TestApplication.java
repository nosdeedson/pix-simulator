package com.E3N.dict.infrastructure;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
        scanBasePackages = {
                "com.E3N.dict",
        }
)
@EntityScan(basePackages = "com.E3N.dict.infrastructure")
@EnableJpaRepositories(basePackages = "com.E3N.dict.infrastructure")
public class TestApplication {
}
