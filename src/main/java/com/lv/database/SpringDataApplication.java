package com.lv.database;

import com.lv.database.jpa.entity.PersonJpa;
import com.lv.database.jpa.springdata.PersonSpringDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class SpringDataApplication implements CommandLineRunner {
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    private final PersonSpringDataRepository repository;

    public SpringDataApplication(PersonSpringDataRepository repository) {
        this.repository = repository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringDataApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("All users: {}", repository.findAll());
        log.info("Getting user id 1001: {}", repository.findById(1001));
        log.info("Inserting new user, rowsAffected: {}", repository.save(new PersonJpa("Sara", "Veracruz", new Date())));
        log.info("All users: {}", repository.findAll());
        log.info("Updating user 1003, rowsAffected: {}", repository.save(new PersonJpa(1003, "Miguel", "Tlaxcala", new Date())));
        log.info("All users: {}", repository.findAll());
        log.info("Deleting user id 1002");
        repository.deleteById(1002);
        log.info("All users: {}", repository.findAll());
    }
}
