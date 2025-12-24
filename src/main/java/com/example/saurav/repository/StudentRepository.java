package com.example.saurav.repository;

import com.example.saurav.model.Student;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class StudentRepository {

    private final List<Student> data = List.of(
            new Student("S101", "Aarav", "A", 20),
            new Student("S102", "Meera", "B", 21),
            new Student("S103", "Rohan", "A", 22),
            new Student("S104", "Neha", "C", 19),
            new Student("S105", "Isha", "B", 20)
    );

    public Flux<Student> findAll() {
        // Returns many values (Flux)
        return Flux.fromIterable(data);
    }

    public Mono<Student> findById(String id) {
        // Returns 0 or 1 value (Mono)
        return Flux.fromIterable(data)
                .filter(s -> s.id().equalsIgnoreCase(id))
                .next(); // returns first match as Mono<Student>, empty if none
    }
}
