package com.sena.proyecto20;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication (exclude = DataSourceAutoConfiguration.class)
public class Proyecto20Application {

	public static void main(String[] args) {
		SpringApplication.run(Proyecto20Application.class, args);
	}

}
