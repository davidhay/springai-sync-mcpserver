package com.ealanta.mcpserv;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class McpPathLogger implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(McpPathLogger.class);

    @Value("${server.port:8080}") // Inject the port, default to 8080
    private String serverPort;

    @Value("${spring.ai.mcp.server.path:/mcp}") // Inject the MCP path, default to /mcp
    private String mcpPath;

    @Override
    public void run(String... args) throws Exception {
        // Only log if the server is running on an HTTP transport
        // (You might add logic to check if stdio is enabled and skip this log)
        String fullUrl = String.format("http://localhost:%s%s", serverPort, mcpPath);

        log.info("------------------------------------------------------------------");
        log.info("🚀 MCP Server is running and listening at: {}", fullUrl);
        log.info("------------------------------------------------------------------");
    }
}