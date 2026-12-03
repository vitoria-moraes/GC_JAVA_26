package com.gc26.spring.tarefas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TarefasApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(TarefasApplication.class);
        app.setAdditionalProfiles("tarefas");
        app.run(args);
    }
}
