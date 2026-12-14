package com.example.tanzel;

import com.example.tanzel.model.Book;
import com.example.tanzel.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class TanzelApplication {

	public static void main(String[] args) {
		SpringApplication.run(TanzelApplication.class, args);
	}

	@Bean
	CommandLineRunner demonstrateJdbc(BookRepository repository) {
		return args -> {
			System.out.println("=== Демонстрация на JDBC операциите ===");
			System.out.println("Всички книги: " + repository.findAll());
			repository.findById(1).ifPresent(book -> System.out.println("Търсене по ID: " + book));
			Book temporary = repository.save(new Book(null, "Временна книга", "Автор за демонстрация", 2024,
					new BigDecimal("9.99")));
			System.out.println("Добавен запис: " + temporary);
			temporary.setPrice(new BigDecimal("11.50"));
			repository.update(temporary);
			System.out.println("Променен запис: " + repository.findById(temporary.getId()).orElseThrow());
			repository.deleteById(temporary.getId());
			System.out.println("Изтрит е демонстрационният запис с ID " + temporary.getId());
			System.out.println("========================================");
		};
	}

}
