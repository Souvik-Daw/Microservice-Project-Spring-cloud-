package com.microservices.centralConfig;

import java.io.File;
import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
@EnableConfigServer
public class CentralConfigApplication {

	public static void main(String[] args) {
		SpringApplication.run(CentralConfigApplication.class, args);
		System.out.println("Central Config Server is running on port 8888");
	}

	@PostConstruct
    public void checkRepo() {
        File repo = new File("./config-repo");
        System.out.println("Absolute path: " + repo.getAbsolutePath());
        System.out.println("Config-repo exists? " + repo.exists());
        System.out.println("Files: " + Arrays.toString(repo.list()));
    }

}
