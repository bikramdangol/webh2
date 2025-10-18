package com.example.webh2;

import com.example.webh2.controller.Book;
import com.example.webh2.controller.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Webh2Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Webh2Application.class, args);
		Object dataSource = context.getBean("dataSource");
		System.out.println(dataSource);
	}

	@Bean
	CommandLineRunner commandLineRunner(BookRepository bookRepository) {
		return args -> {
			bookRepository.save(new Book(null, "Spring boot", 322, "Mark Heckler"));
		};
	}

}
