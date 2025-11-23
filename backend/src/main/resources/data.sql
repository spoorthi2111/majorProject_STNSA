INSERT INTO alert (severity, description, source, timestamp) VALUES
('CRITICAL', 'Potential DDoS attack detected on ns1.example.com', 'Multiple', '2024-07-30 10:15:00'),
('HIGH', 'Unauthorized login attempt to admin panel from 192.168.1.105', '192.168.1.105', '2024-07-30 09:45:23'),
('MEDIUM', 'Unusual outbound traffic from server DB-01 to unknown IP', 'Server DB-01', '2024-07-30 08:30:11'),
('MEDIUM', 'SSL Certificate for api.example.com expiring in 7 days', 'Certificate Monitor', '2024-07-29 14:22:05'),
('HIGH', 'High CPU usage on primary application server (95%)', 'Server APP-01', '2024-07-29 11:10:37');
INSERT INTO firewall_rule (name, protocol, port, source_ip, action, direction) VALUES
('Allow SSH', 'TCP', '22', '192.168.1.0/24', 'ALLOW', 'INBOUND'),
('Block FTP', 'TCP', '21', '0.0.0.0/0', 'DENY', 'INBOUND'),
('Allow HTTP', 'TCP', '80', '0.0.0.0/0', 'ALLOW', 'INBOUND'),
('Allow HTTPS', 'TCP', '443', '0.0.0.0/0', 'ALLOW', 'INBOUND'),
('Default Deny', 'ANY', 'any', '0.0.0.0/0', 'DENY', 'INBOUND');