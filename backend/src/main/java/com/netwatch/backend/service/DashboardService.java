package com.netwatch.backend.service;

import com.netwatch.backend.model.Alert;
import com.netwatch.backend.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private AlertRepository alertRepository;
    
    @Autowired
    private NetworkMonitorService networkMonitorService;
    
    @Autowired
    private FirewallService firewallService;
    
    @Autowired
    private IdsService idsService;  // <-- ADD THIS FOR IDS INTEGRATION

    public DashboardStats getDashboardStats() {
        DashboardStats stats = new DashboardStats();
        
        // Get threat summary from IDS Service instead of simple count
        stats.setActiveAlerts(idsService.getThreatSummary());  // <-- UPDATED THIS
        
        // Get REAL bandwidth usage from NetworkMonitorService
        stats.setBandwidthUsage(networkMonitorService.getBandwidthUsage());
        stats.setBandwidthStatus("Live network throughput");
        
        // Get REAL system health from NetworkMonitorService
        stats.setSystemHealth(networkMonitorService.getSystemHealth());
        stats.setSystemHealthStatus("Real-time system monitoring");
        
        // Get REAL firewall status from FirewallService
        stats.setFirewallStatus("Active");
        stats.setFirewallStatusDetail(firewallService.getFirewallStatus());

        return stats;
    }

    public List<Alert> getRecentAlerts() {
        return alertRepository.findTop5ByOrderByTimestampDesc();
    }

    // Add this method to count by severity
    public long countAlertsBySeverity(Alert.Severity severity) {
        return alertRepository.countBySeverity(severity);
    }

    // DashboardStats inner class
    public static class DashboardStats {
        private String activeAlerts;  // <-- CHANGED FROM long TO String
        private String bandwidthUsage;
        private String bandwidthStatus;
        private String systemHealth;
        private String systemHealthStatus;
        private String firewallStatus;
        private String firewallStatusDetail;

        // Getters and Setters - UPDATED for activeAlerts
        public String getActiveAlerts() { return activeAlerts; }
        public void setActiveAlerts(String activeAlerts) { this.activeAlerts = activeAlerts; }

        public String getBandwidthUsage() { return bandwidthUsage; }
        public void setBandwidthUsage(String bandwidthUsage) { this.bandwidthUsage = bandwidthUsage; }

        public String getBandwidthStatus() { return bandwidthStatus; }
        public void setBandwidthStatus(String bandwidthStatus) { this.bandwidthStatus = bandwidthStatus; }

        public String getSystemHealth() { return systemHealth; }
        public void setSystemHealth(String systemHealth) { this.systemHealth = systemHealth; }

        public String getSystemHealthStatus() { return systemHealthStatus; }
        public void setSystemHealthStatus(String systemHealthStatus) { this.systemHealthStatus = systemHealthStatus; }

        public String getFirewallStatus() { return firewallStatus; }
        public void setFirewallStatus(String firewallStatus) { this.firewallStatus = firewallStatus; }

        public String getFirewallStatusDetail() { return firewallStatusDetail; }
        public void setFirewallStatusDetail(String firewallStatusDetail) { this.firewallStatusDetail = firewallStatusDetail; }
    }
}