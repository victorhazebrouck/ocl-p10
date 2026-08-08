package com.ycyw.demo;

import com.ycyw.demo.auth.user.AuthUserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner initUsers(AuthUserService service) {
        return args -> {
            service.signupEmailPassword("client@client.com", "client", "USER").block();
            service.signupEmailPassword("helper@helper.com", "helper", "HELPER").block();
            service.signupEmailPassword("helper1@helper.com", "helper1", "HELPER").block();
        };
    }
}
