package com.ealanta.mcpserv;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@ConfigurationProperties(prefix = "mcp")
public class McpTools {

    private Map<String, String> docs;

    public void setDocs(Map<String, String> docs) {
        this.docs = docs;
    }

    //@McpTool(
    //        name="read_doc",
    //        description="Reads the contents of a document given its ID."
    //)
    public String readDoc(@McpToolParam(description = "Reads the content of a document given its ID") String docId) {
        if(docs.containsKey(docId)){
            return docs.get(docId);
        }else{
            throw new IllegalArgumentException("Document with id %s not found".formatted(docId));
        }
    }
}
