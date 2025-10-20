package com.example.lab500;

import com.example.lab500.model.Operator;
import com.example.lab500.repository.OperatorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DevDataLoader {
    @Bean
    CommandLineRunner initOperators(OperatorRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(Operator.builder().name("Алия С.").department("IT").build());
                repo.save(Operator.builder().name("Нурлан К.").department("Sales").build());
                repo.save(Operator.builder().name("Мария П.").department("Marketing").build());
            }
        };
    }
}
