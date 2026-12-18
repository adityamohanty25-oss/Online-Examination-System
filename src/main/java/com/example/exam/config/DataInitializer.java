package com.example.exam.config;

import com.example.exam.model.Question;
import com.example.exam.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedQuestions(QuestionRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Question("Which keyword is used to inherit a class in Java?", "implements", "extends", "inherits", "instanceof", "B"));
                repository.save(new Question("Which component stores data in a relational database?", "Table", "Browser", "CSS", "Router", "A"));
                repository.save(new Question("Which HTTP method is commonly used to retrieve data?", "POST", "DELETE", "GET", "PATCH", "C"));
                repository.save(new Question("Which of these is a Java primitive type?", "String", "Integer", "boolean", "Scanner", "C"));
                repository.save(new Question("What does SQL stand for?", "Structured Query Language", "Simple Question List", "System Queue Logic", "Standard Quick Link", "A"));
                repository.save(new Question("Which annotation marks a JPA entity?", "@Controller", "@Entity", "@Autowired", "@Bean", "B"));
                repository.save(new Question("Which port is the default for this Spring Boot app?", "3306", "5432", "8080", "27017", "C"));
                repository.save(new Question("Which password storage approach is safer?", "Plain text", "Base64 only", "BCrypt hash", "Store in source code", "C"));
                repository.save(new Question("Which HTML element creates a hyperlink?", "<image>", "<a>", "<linkbutton>", "<href>", "B"));
                repository.save(new Question("Which Java collection does not allow duplicate elements?", "ArrayList", "HashSet", "LinkedList", "Vector", "B"));
            }
        };
    }
}
