package com.ust.capstone;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/** Supplied. Prints the readiness lines when the service has started. Do not edit. */
@Component
public class StartupInfo implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;
    private final String readinessCode;

    public StartupInfo(JdbcTemplate jdbcTemplate, @Value("${capstone.readiness-code}") String readinessCode) {
        this.jdbcTemplate = jdbcTemplate;
        this.readinessCode = readinessCode;
    }

    @Override
    public void run(String... args) {
        Integer courseCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM courses", Integer.class);
        System.out.println("READINESS_CODE=" + readinessCode);
        System.out.println("COURSES_IN_DATABASE=" + courseCount);
    }
}
