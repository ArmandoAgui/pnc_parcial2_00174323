package sv.edu.uca.plantillabase1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import sv.edu.uca.plantillabase1.config.PostgresDatabaseInitializer;

@SpringBootApplication
public class PlantillaBase1Application {

    public static void main(String[] args) {
        PostgresDatabaseInitializer.createDatabaseIfMissing();
        SpringApplication.run(PlantillaBase1Application.class, args);
    }
}
