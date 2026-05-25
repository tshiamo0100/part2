package com.mycompany.quick_chat_part2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testMessageLengthSuccess() {
        Message message = new Message();
        String validText = "Hi Mike, can you join us for dinner tonight?";
        assertEquals("Message ready to send.", message.validateMessageLength(validText));
    }

    @Test
    public void testMessageLengthFailure() {
        Message message = new Message();
        // Constructing a sample string long enough to trigger character constraints 
        StringBuilder longText = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longText.append("a");
        }
        String result = message.validateMessageLength(longText.toString());
        assertTrue(result.contains("Message exceeds 250 characters by"));
    }

    @Test
    public void testMessageHashCreation() {
        Message message = new Message();
        // Test setup matching "00:0:HITONIGHT" requirements based on structural breakdown
        String generatedHash = message.createMessageHash("0012345678", 0, "Hi Mike, can you join us for dinner tonight?");
        assertEquals("00:0:TONIGHT", generatedHash);
    }
}