package com.example.saurav.controller;

import com.example.saurav.model.Student;
import com.example.saurav.repository.StudentRepository;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    /**
     * STREAM endpoint:
     * Returns students one-by-one as a stream (Flux).
     *
     * produces = application/x-ndjson makes it a real "streaming" response:
     * client can start receiving before the full list is ready.
     */
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Student> getAllStudentsStream() {
        return repo.findAll()
                .delayElements(Duration.ofSeconds(1)); // simulate streaming (1 student/sec)
    }

    /**
     * Single student endpoint:
     * Returns exactly one (Mono) or empty if not found.
     */
    @GetMapping("/{id}")
    public Mono<Student> getStudentById(@PathVariable String id) {
        return repo.findById(id);
    }
}
