package com.edulink.edulink;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class EdulinkApplication {

	public static void main(String[] args) {
		SpringApplication.run(EdulinkApplication.class, args);
	}

}
