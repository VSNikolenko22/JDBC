package com.example.tanzel;

import com.example.tanzel.model.Song;
import com.example.tanzel.repository.SongRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TanzelApplication {

	public static void main(String[] args) {
		SpringApplication.run(TanzelApplication.class, args);
	}

	@Bean
	CommandLineRunner demonstrateJdbc(SongRepository repository) {
		return args -> {
			System.out.println("=== Демонстрация на JDBC операциите ===");
			System.out.println("Всички песни: " + repository.findAll());
			repository.findById(1).ifPresent(song -> System.out.println("Търсене по ID: " + song));
			Song temporary = repository.save(new Song(null, "Временна песен", "Изпълнител за демонстрация", "Поп", 120));
			System.out.println("Добавен запис: " + temporary);
			temporary.setDurationSeconds(130);
			repository.update(temporary);
			System.out.println("Променен запис: " + repository.findById(temporary.getId()).orElseThrow());
			repository.deleteById(temporary.getId());
			System.out.println("Изтрита е демонстрационната песен с ID " + temporary.getId());
			System.out.println("========================================");
		};
	}

}
