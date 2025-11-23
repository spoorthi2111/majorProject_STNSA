package com.netwatch.backend.model;

import jakarta.persistence.*;

@Entity
public class FirewallRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String protocol;
    private String port;
    private String sourceIp;
    private String action;
    private String direction;

    public FirewallRule() {}

    public FirewallRule(String name, String protocol, String port, String sourceIp, String action, String direction) {
        this.name = name;
        this.protocol = protocol;
        this.port = port;
        this.sourceIp = sourceIp;
        this.action = action;
        this.direction = direction;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getProtocol() { return protocol; }
    public void setProtocol(String protocol) { this.protocol = protocol; }
    public String getPort() { return port; }
    public void setPort(String port) { this.port = port; }
    public String getSourceIp() { return sourceIp; }
    public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }
}