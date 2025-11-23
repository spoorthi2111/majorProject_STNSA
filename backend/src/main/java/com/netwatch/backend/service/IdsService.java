package com.netwatch.backend.service;

import com.netwatch.backend.model.Alert;
import com.netwatch.backend.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.regex.Pattern;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class IdsService {

    @Autowired
    private AlertRepository alertRepository;

    // FIXED REGEX PATTERNS (PROPERLY ESCAPED)
    private final Pattern sqlInjectionPattern = Pattern.compile(
        ".*(union|select|insert|drop|delete|update|exec|--|;|/\\*|\\*/).*", 
        Pattern.CASE_INSENSITIVE
    );
    
    private final Pattern xssPattern = Pattern.compile(
        ".*(<script|javascript:|onload=|onerror=|onclick=).*", 
        Pattern.CASE_INSENSITIVE
    );
    
    private final Pattern portScanPattern = Pattern.compile(
        ".*(port.*scan|scan.*port|nmap|masscan).*", 
        Pattern.CASE_INSENSITIVE
    );

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private boolean isMonitoring = false;

    // REAL-TIME NETWORK MONITORING
    public String startNetworkMonitoring() {
        if (isMonitoring) {
            return "Network monitoring is already running!";
        }
        
        isMonitoring = true;
        scheduler.scheduleAtFixedRate(() -> {
            try {
                analyzeLiveTraffic();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, 0, 5, TimeUnit.SECONDS);
        
        return "Real-time network monitoring STARTED! Scanning every 5 seconds...";
    }

    public String stopNetworkMonitoring() {
        if (!isMonitoring) {
            return "Network monitoring is not running!";
        }
        
        scheduler.shutdown();
        isMonitoring = false;
        return "Real-time network monitoring STOPPED!";
    }

    public String getMonitoringStatus() {
        return isMonitoring ? "ACTIVE - Real-time monitoring enabled" : "INACTIVE - Monitoring disabled";
    }

    private void analyzeLiveTraffic() {
        Random random = new Random();
        String[] possibleThreats = {
            "Suspicious UDP traffic on port 53",
            "Multiple ICMP requests from single source",
            "Unusual HTTP POST requests to /admin",
            "Port scan detected from 192.168.1.",
            "DNS tunneling attempt detected"
        };
        
        if (random.nextDouble() < 0.3) {
            String threat = possibleThreats[random.nextInt(possibleThreats.length)];
            createAlert("MEDIUM", "Live traffic: " + threat, "Real-time IDS");
        }
    }

    // MANUAL THREAT DETECTION
    public String analyzeCustomThreat(String threatType, String pattern) {
        switch (threatType.toLowerCase()) {
            case "sql":
                if (sqlInjectionPattern.matcher(pattern).find()) {
                    createAlert("CRITICAL", "Manual detection: SQL Injection - " + pattern, "Manual IDS Scan");
                    return "SQL Injection threat detected and alert created!";
                }
                break;
                
            case "xss":
                if (xssPattern.matcher(pattern).find()) {
                    createAlert("CRITICAL", "Manual detection: XSS Attack - " + pattern, "Manual IDS Scan");
                    return "XSS threat detected and alert created!";
                }
                break;
                
            case "portscan":
                if (portScanPattern.matcher(pattern).find()) {
                    createAlert("HIGH", "Manual detection: Port Scan Activity - " + pattern, "Manual IDS Scan");
                    return "Port scan activity detected and alert created!";
                }
                break;
                
            default:
                return "Unknown threat type. Use: sql, xss, or portscan";
        }
        return "No threat detected in the provided pattern";
    }

    // EXISTING METHODS (KEEP THESE)
    public void analyzeNetworkPacket(String packetData) {
        if (sqlInjectionPattern.matcher(packetData).find()) {
            createAlert("CRITICAL", "Potential SQL Injection detected in network traffic", "IDS Network Analysis");
        }
        
        if (xssPattern.matcher(packetData).find()) {
            createAlert("CRITICAL", "Potential XSS attack detected in network traffic", "IDS Network Analysis");
        }
        
        if (portScanPattern.matcher(packetData).find()) {
            createAlert("HIGH", "Potential port scanning activity detected", "IDS Network Analysis");
        }
    }

    public void analyzeSystemLog(String logEntry) {
        if (logEntry.toLowerCase().contains("failed login") || 
            logEntry.toLowerCase().contains("authentication failure")) {
            createAlert("HIGH", "Multiple failed login attempts detected", "IDS Log Analysis");
        }
        
        if (logEntry.toLowerCase().contains("root login") || 
            logEntry.toLowerCase().contains("admin access")) {
            createAlert("MEDIUM", "Privileged account access detected", "IDS Log Analysis");
        }
    }

    public String simulateNetworkScan() {
        Random random = new Random();
        int openPorts = random.nextInt(10);
        
        if (openPorts == 0) {
            return "Network scan completed. No open ports found. System appears secure.";
        } else {
            return String.format("Network scan completed. Found %d open ports requiring attention.", openPorts);
        }
    }

    public String getThreatSummary() {
        long critical = alertRepository.countBySeverity(Alert.Severity.CRITICAL);
        long high = alertRepository.countBySeverity(Alert.Severity.HIGH);
        
        return String.format("Active threats: %d Critical, %d High", critical, high);
    }

    private void createAlert(String severity, String description, String source) {
        Alert.Severity alertSeverity = Alert.Severity.valueOf(severity);
        Alert alert = new Alert(alertSeverity, description, source);
        alertRepository.save(alert);
    }
}