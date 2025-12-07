package com.example.jr.team_search.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "team_assignment")
public class TeamAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "team_name", nullable = false)
    private String teamName;

    @Column(name = "service")
    private String service;

    @Column(name = "product")
    private String product;

    @Column(name = "payment_engine")
    private String paymentEngine;

    @Column(name = "channel")
    private String channel;

    public TeamAssignment() {}

    public TeamAssignment(String teamName, String service, String product, String paymentEngine, String channel) {
        this.teamName = teamName;
        this.service = service;
        this.product = product;
        this.paymentEngine = paymentEngine;
        this.channel = channel;
    }

    public Long getId() {
        return id;
    }

    public String getTeamName() {
        return teamName;
    }

    public String getService() {
        return service;
    }

    public String getProduct() {
        return product;
    }

    public String getPaymentEngine() {
        return paymentEngine;
    }

    public String getChannel() {
        return channel;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public void setService(String service) {
        this.service = service;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public void setPaymentEngine(String paymentEngine) {
        this.paymentEngine = paymentEngine;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
