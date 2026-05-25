package com.mycompany.quick_chat_part2;

import java.util.Random;

public class Message {
    
    public boolean checkMessageID(String messageID) {
        return messageID != null && messageID.length() <= 10;
    }

    public boolean checkRecipientCell(String cellNumber) {
        //  cell number starts with '+' country code and contains digits up to 12 total charcaters
        return cellNumber != null && cellNumber.startsWith("+") && cellNumber.length() <= 12;
    }

    public String createMessageHash(String messageID, int msgNumber, String messageText) {
        // Message Hash rules: First two digits of ID : counter : first and last words in all caps
        String cleanId = messageID.length() >= 2 ? messageID.substring(0, 2) : "00";
        
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0].toUpperCase() : "";
        String lastWord = words.length > 0 ? words[words.length - 1].toUpperCase() : "";
        
        // Strip punctuation from words to match the test string expectations (e.g., "TONIGHT?" -> "TONIGHT")
        firstWord = firstWord.replaceAll("[^A-Z]", "");
        lastWord = lastWord.replaceAll("[^A-Z]", "");
        
        return cleanId + ":" + msgNumber + ":" + lastWord; 
    }

    public String generateMessageID() {
        Random rand = new Random();
        long num = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(num);
    }

    public String validateMessageLength(String messageText) {
        if (messageText.length() > 250) {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size of characters.";
        }
        return "Message ready to send.";
    }
}
