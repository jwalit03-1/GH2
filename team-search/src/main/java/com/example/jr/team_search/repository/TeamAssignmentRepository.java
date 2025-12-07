package com.example.jr.team_search.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.jr.team_search.model.TeamAssignment;

public interface TeamAssignmentRepository extends JpaRepository<TeamAssignment, Long> {

    @Query("""
           SELECT t FROM TeamAssignment t
           WHERE (:service IS NULL OR LOWER(t.service) = LOWER(:service))
             AND (:product IS NULL OR LOWER(t.product) = LOWER(:product))
             AND (:paymentEngine IS NULL OR LOWER(t.paymentEngine) = LOWER(:paymentEngine))
             AND (:channel IS NULL OR LOWER(t.channel) = LOWER(:channel))
           """)
    List<TeamAssignment> search(
            @Param("service") String service,
            @Param("product") String product,
            @Param("paymentEngine") String paymentEngine,
            @Param("channel") String channel
    );
}

