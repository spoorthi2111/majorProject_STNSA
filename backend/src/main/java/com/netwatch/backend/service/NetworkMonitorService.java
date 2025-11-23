package com.netwatch.backend.service;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class NetworkMonitorService {
    private final Random random = new Random();
    
    public String getBandwidthUsage() {
        // Simulate network traffic (will be replaced with real OSHI later)
        double bandwidth = 25 + (random.nextDouble() * 75); // 25-100 Mbps
        return String.format("%.1f Mbps", bandwidth);
    }

    public String getSystemHealth() {
        // Simulate system health monitoring
        String[] statuses = {"Optimal", "Good", "Stable", "Warning"};
        return statuses[random.nextInt(statuses.length)];
    }
}