package com.ealanta.mcpserv;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class McpToolsTest {

    @Autowired
    private McpTools mcpTools;

    @Test
    void readDoc_success() {
        String docId = "deposition.md";
        String expectedContent = "This deposition covers the testimony of Angela Smith, P.E.";
        String actualContent = mcpTools.readDoc(docId);
        assertEquals(expectedContent, actualContent);
    }

    @Test
    void readDoc_failure() {
        String docId = "non_existent_doc.md";
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            mcpTools.readDoc(docId);
        });
        String expectedMessage = "Document with id non_existent_doc.md not found";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }
}
