package com.jpa.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages="com.jpa.test")
public class SpringBootDevToolsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDevToolsApplication.class, args);
	}

}
