package com.smartrack.smarttrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SmarTrackApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmarTrackApplication.class, args);
    }
}
