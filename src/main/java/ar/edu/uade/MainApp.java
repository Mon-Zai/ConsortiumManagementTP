package ar.edu.uade;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
		"ar.edu.uade.*",
})
public class MainApp implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(MainApp.class, args);
		System.out.println("Successfull init");
	}

	@Override
	public void run(String... args) throws Exception {

		}
		
		
	}




