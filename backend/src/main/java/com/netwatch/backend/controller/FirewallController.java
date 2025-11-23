package com.netwatch.backend.controller;

import com.netwatch.backend.model.FirewallRule;
import com.netwatch.backend.service.FirewallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/firewall")
public class FirewallController {

    @Autowired
    private FirewallService firewallService;

    @GetMapping("/rules")
    public List<FirewallRule> getAllRules() {
        return firewallService.getAllRules();
    }

    @PostMapping("/rules")
    public FirewallRule createRule(@RequestBody FirewallRule rule) {
        return firewallService.createRule(rule);
    }

    @DeleteMapping("/rules/{id}")
    public void deleteRule(@PathVariable Long id) {
        firewallService.deleteRule(id);
    }

    @GetMapping("/status")
    public String getFirewallStatus() {
        return firewallService.getFirewallStatus();
    }
}