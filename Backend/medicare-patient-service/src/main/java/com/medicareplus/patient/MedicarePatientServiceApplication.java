package com.medicareplus.patient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MedicarePatientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MedicarePatientServiceApplication.class, args);
    }

}
