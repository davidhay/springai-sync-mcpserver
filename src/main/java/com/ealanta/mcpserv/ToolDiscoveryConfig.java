package com.ealanta.mcpserv;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.CommandLineRunner;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.definition.ToolDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolDiscoveryConfig {

    /**
     * This CommandLineRunner runs once after the application context is loaded,
     * allowing you to inspect the ToolCallbackProvider which contains all
     * tools aggregated from configured MCP Servers and local @Tool beans.
     */
    @Bean
    public CommandLineRunner listMcpTools(ToolCallbackProvider toolCallbackProvider) {
        return args -> {
            System.out.println("--- MCP Tool Discovery ---");

            // Get all tool callbacks (for local tools and remote MCP tools)
            toolCallbackProvider.getToolCallbacks();

            if (toolCallbackProvider.getToolCallbacks().length == 0) {
                System.out.println("No MCP or local tools were found.");
                return;
            }

            for (ToolCallback toolDef : toolCallbackProvider.getToolCallbacks()) {
                // The ToolDefinition contains the schema the LLM will use
                System.out.println("Tool Found:");
                ToolDefinition toolDefinition = toolDef.getToolDefinition();
                System.out.println("  Name: " + toolDefinition.name());
                System.out.println("  Description: " + toolDefinition.description());
                System.out.println("  InputSchema: " + toolDefinition.inputSchema());
                System.out.println("---");
            }

            System.out.println("--- Tool Listing Complete ---");
        };
    }
}
