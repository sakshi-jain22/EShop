package com.shoppers.startup;

import org.springframework.boot.SpringApplication;

public class TestStartupApplication {

	public static void main(String[] args) {
		SpringApplication.from(StartupApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
