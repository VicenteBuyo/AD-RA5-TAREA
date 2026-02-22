package es.cifpcarlos3.tarea5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@SpringBootApplication
public class Tarea5Application {

    public static void main(String[] args) {
        SpringApplication.run(Tarea5Application.class, args);

    }

}
