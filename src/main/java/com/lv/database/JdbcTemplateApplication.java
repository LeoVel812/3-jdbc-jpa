package com.lv.database;

import com.lv.database.jdbc.entity.Person;
import com.lv.database.jdbc.PersonJdbcDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

//To test JdbcTemplate:
// 0. Comment @SpringBootApplication of JpaApplication and SpringDataApplication
// 1. Uncomment table creation on data.sql
// 2. Uncomment @Repository in PersonJdbcDao
// 3. Uncomment the following annotation:
//@SpringBootApplication
public class JdbcTemplateApplication implements CommandLineRunner {
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    private final PersonJdbcDao dao;

    public JdbcTemplateApplication(PersonJdbcDao dao) {
        this.dao = dao;
    }

    public static void main(String[] args) {
        SpringApplication.run(JdbcTemplateApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("All users: {}", dao.findAll());
        log.info("Getting user id 1001: {}", dao.findById(1001));
        log.info("Deleting user id 1002, rows affected: {}", dao.deleteById(1002));
        log.info("All users: {}", dao.findAll());
        log.info("Inserting new user, rowsAffected: {}", dao.insert(new Person(1005, "Sara", "Veracruz", new Date())));
        log.info("All users: {}", dao.findAll());
        log.info("Updating a user 1003, rowsAffected: {}", dao.update(new Person(1003, "Miguel", "Tlaxcala", new Date())));
        log.info("All users: {}", dao.findAll());
    }
}
