package com.evaluation.suivi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SuiviEvaluationApplication {

    public static void main(String[] args) {
        SpringApplication.run(SuiviEvaluationApplication.class, args);
    }

}
