package com.jiraws.library.configuration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan("com.jiraws.library.book.model")
@EnableJpaRepositories(basePackages = "com.jiraws.library.book.persistence")
@SpringBootApplication(scanBasePackages= {
		"com.jiraws.library","com.dongmo.backend"
})
public class BackendApplication{

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

}
