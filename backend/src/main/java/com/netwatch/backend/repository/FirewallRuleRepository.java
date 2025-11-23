package com.netwatch.backend.repository;

import com.netwatch.backend.model.FirewallRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FirewallRuleRepository extends JpaRepository<FirewallRule, Long> {
    List<FirewallRule> findByAction(String action);
    List<FirewallRule> findByDirection(String direction);
}