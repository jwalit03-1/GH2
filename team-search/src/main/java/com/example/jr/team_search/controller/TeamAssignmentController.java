package com.example.jr.team_search.controller;


import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.jr.team_search.model.TeamAssignment;
import com.example.jr.team_search.repository.TeamAssignmentRepository;

@RestController
@RequestMapping("/api/teams")
@CrossOrigin // in case you serve UI from elsewhere
public class TeamAssignmentController {

    private final TeamAssignmentRepository repository;

    public TeamAssignmentController(TeamAssignmentRepository repository) {
        this.repository = repository;
    }

    // Simple endpoint to list all (useful for testing)
    @GetMapping
    public List<TeamAssignment> findAll() {
        return repository.findAll();
    }

    /**
     * Example calls:
     *  /api/teams/search?service=ABC&product=XYZ
     *  /api/teams/search?service=ABC
     *  /api/teams/search?channel=WEB&product=CARD&paymentEngine=PE1
     */
    @GetMapping("/search")
    public List<TeamAssignment> search(
            @RequestParam(required = false) String service,
            @RequestParam(required = false) String product,
            @RequestParam(required = false) String paymentEngine,
            @RequestParam(required = false) String channel
    ) {
        // Convert empty strings to null so they are ignored in the query
        service = normalize(service);
        product = normalize(product);
        paymentEngine = normalize(paymentEngine);
        channel = normalize(channel);

        return repository.search(service, product, paymentEngine, channel);
    }

    private String normalize(String value) {
        if (value == null) return null;
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
