package com.cyd.freeworld.login;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Hello world!
 *
 */
@SpringBootApplication(scanBasePackages = {"com.cyd.freeworld.login.**","com.cyd.freeworld.common"})
@EnableMongoRepositories(basePackages = {"com.cyd.freeworld.login.**","com.cyd.freeworld.common"})
public class LoginApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(LoginApplication.class);
    }
}
