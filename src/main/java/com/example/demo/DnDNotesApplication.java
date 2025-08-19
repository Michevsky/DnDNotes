package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static database.DataBaseConnection.connect;

@SpringBootApplication
public class DnDNotesApplication {

	public static void main(String[] args) {
		connect();
		SpringApplication.run(DnDNotesApplication.class, args);
	}

}
