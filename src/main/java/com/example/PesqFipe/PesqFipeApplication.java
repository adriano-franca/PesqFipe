package com.example.PesqFipe;

import com.example.PesqFipe.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PesqFipeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(PesqFipeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.exibeMenu();
	}
}