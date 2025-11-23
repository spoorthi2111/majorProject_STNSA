package com.netwatch.backend.controller;

import com.netwatch.backend.service.IdsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ids")
public class IdsController {

    @Autowired
    private IdsService idsService;

    // REAL-TIME MONITORING ENDPOINTS
    @PostMapping("/monitoring/start")
    public Map<String, String> startMonitoring() {
        String result = idsService.startNetworkMonitoring();
        return Map.of("status", "success", "message", result);
    }

    @PostMapping("/monitoring/stop")
    public Map<String, String> stopMonitoring() {
        String result = idsService.stopNetworkMonitoring();
        return Map.of("status", "success", "message", result);
    }

    @GetMapping("/monitoring/status")
    public Map<String, String> getMonitoringStatus() {
        String status = idsService.getMonitoringStatus();
        return Map.of("status", status);
    }

    // MANUAL THREAT DETECTION ENDPOINT
    @PostMapping("/analyze/manual")
    public Map<String, String> analyzeManualThreat(
            @RequestParam String threatType,
            @RequestParam String pattern) {
        String result = idsService.analyzeCustomThreat(threatType, pattern);
        return Map.of("result", result);
    }

    // EXISTING ENDPOINTS (KEEP THESE)
    @PostMapping("/analyze/packet")
    public Map<String, String> analyzeNetworkPacket(@RequestBody Map<String, String> request) {
        String packetData = request.get("packetData");
        idsService.analyzeNetworkPacket(packetData);
        return Map.of("status", "success", "message", "Packet analysis completed");
    }

    @PostMapping("/analyze/log")
    public Map<String, String> analyzeSystemLog(@RequestBody Map<String, String> request) {
        String logEntry = request.get("logEntry");
        idsService.analyzeSystemLog(logEntry);
        return Map.of("status", "success", "message", "Log analysis completed");
    }

    @GetMapping("/scan-network")
    public Map<String, String> scanNetwork() {
        String result = idsService.simulateNetworkScan();
        return Map.of("result", result);
    }

    @GetMapping("/threat-summary")
    public Map<String, String> getThreatSummary() {
        String summary = idsService.getThreatSummary();
        return Map.of("summary", summary);
    }

    @GetMapping("/test-threat")
    public Map<String, String> testThreatDetection() {
        idsService.analyzeNetworkPacket("SELECT * FROM users; DROP TABLE users; --");
        idsService.analyzeNetworkPacket("<script>alert('XSS')</script>");
        idsService.analyzeSystemLog("Failed login attempt for user 'admin'");
        
        return Map.of("status", "success", "message", "Test threats generated");
    }
}