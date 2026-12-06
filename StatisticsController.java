package com.mtrxxp.firstjavacrud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatisticsController {

    public record Statistics(long totalCustomers, String contributorStudentId) {
    }

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/customers/statistics")
    public Statistics statistics() {
        return new Statistics(repository.count(), "79828");
    }
}
