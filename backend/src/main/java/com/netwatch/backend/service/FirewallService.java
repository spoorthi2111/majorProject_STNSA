package com.netwatch.backend.service;

import com.netwatch.backend.model.FirewallRule;
import com.netwatch.backend.repository.FirewallRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FirewallService {

    @Autowired
    private FirewallRuleRepository firewallRuleRepository;

    public List<FirewallRule> getAllRules() {
        return firewallRuleRepository.findAll();
    }

    public FirewallRule createRule(FirewallRule rule) {
        return firewallRuleRepository.save(rule);
    }

    public void deleteRule(Long id) {
        firewallRuleRepository.deleteById(id);
    }

    public String getFirewallStatus() {
        long totalRules = firewallRuleRepository.count();
        long allowRules = firewallRuleRepository.findByAction("ALLOW").size();
        long denyRules = firewallRuleRepository.findByAction("DENY").size();
        
        return String.format("Active (%d rules: %d ALLOW, %d DENY)", totalRules, allowRules, denyRules);
    }
}