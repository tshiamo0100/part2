package com.mycompany.quick_chat_part2;

import java.util.Scanner;

public class Quick_Chat_Part2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login authSystem = new Login();
        Message messageEngine = new Message();

        System.out.println("--- Part 1: Account Registration ---");
        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();
        System.out.print("Enter Username: ");
        String user = input.nextLine();
        System.out.print("Enter Password: ");
        String pass = input.nextLine();
        System.out.print("Enter South African Cell Phone Number (with Country Code e.g. +27xxxxxxxxx): ");
        String cell = input.nextLine();

        // Attempt registration and output structural response message
        String regStatus = authSystem.registerUser(user, pass, cell);
        System.out.println("\nSystem Response: " + regStatus);

        // Terminate app if the registration conditions are not successfully met
        if (!regStatus.equals("Username successfully captured.")) {
            System.out.println("Registration failed due to formatting errors. Please restart the application.");
            input.close();
            return;
        }

        System.out.println("\n--- Part 1: Account Login ---");
        System.out.print("Enter Username: ");
        String loginUser = input.nextLine();
        System.out.print("Enter Password: ");
        String loginPass = input.nextLine();

        // Validate credentials against registered user properties
        boolean isLoggedIn = authSystem.loginUser(loginUser, loginPass);
        System.out.println("\nSystem Response: " + authSystem.returnLoginStatus(isLoggedIn));

        // Break application execution early if user fails authentication step
        if (!isLoggedIn) {
            input.close();
            return;
        }

        System.out.println("\n=================================");
        System.out.println("Welcome to QuickChat.");
        System.out.println("=================================");
        
        System.out.print("Users should define how many messages they wish to enter: ");
        int totalMessages = input.nextInt();
        input.nextLine(); // Clear scanner input stream buffer

        int accumulatedSentMessages = 0;
        
        // Track input attributes dynamically using parallel arrays for the final report
        String[] messageIDs = new String[totalMessages];
        String[] messageHashes = new String[totalMessages];
        String[] recipients = new String[totalMessages];
        String[] messagesText = new String[totalMessages];

        // Process loops for the user-defined amount of messages
        for (int i = 0; i < totalMessages; i++) {
            System.out.println("\n--- Composing Message " + (i + 1) + " of " + totalMessages + " ---");
            
            // Auto-generate safe Tracking ID numbers 
            String msgID = messageEngine.generateMessageID();
            System.out.println("Message ID generated: " + msgID);
            
            System.out.print("Enter Recipient Number (e.g. +27718693002): ");
            String recipient = input.nextLine();
            
            String msgText = "";
            boolean isLengthValid = false;
            
            // Loop text entry until string payload length meets standard constraints
            while (!isLengthValid) {
                System.out.print("Enter Message text (Max 250 characters): ");
                msgText = input.nextLine();
                String validationResult = messageEngine.validateMessageLength(msgText);
                System.out.println("System Status: " + validationResult);
                
                if (validationResult.equals("Message ready to send.")) {
                    isLengthValid = true;
                }
            }

            // Create contextual message tracking hash string using custom index positions
            String hash = messageEngine.createMessageHash(msgID, i, msgText);

            // Numeric Action Decision Menu Block 
            boolean loopMenu = true;
            while (loopMenu) {
                System.out.println("\nChoose one of the following features from the numeric menu:");
                System.out.println("1) Send Message");
                System.out.println("2) Show recently sent messages (Coming Soon)");
                System.out.println("3) Quit Application");
                System.out.print("Selection: ");
                int featureChoice = input.nextInt();
                input.nextLine(); // Clear buffer

                if (featureChoice == 1) {
                    // Sub-menu for handling message sending statuses
                    System.out.println("\nChoose action handling option:");
                    System.out.println("  * Select 1 to: Send Message");
                    System.out.println("  * Select 2 to: Disregard Message");
                    System.out.println("  * Select 3 to: Store Message to send later");
                    System.out.print("  Selection: ");
                    int processingChoice = input.nextInt();
                    input.nextLine(); // Clear buffer

                    switch (processingChoice) {
                        case 1:
                            System.out.println("“Message successfully sent”");
                            accumulatedSentMessages++;
                            loopMenu = false;
                            break;
                        case 2:
                            System.out.println("“Press 0 to delete the message”");
                            loopMenu = false;
                            break;
                        case 3:
                            System.out.println("“Message successfully stored”");
                            loopMenu = false;
                            break;
                        default:
                            System.out.println("Invalid processing option. Please try again.");
                    }
                } 
                else if (featureChoice == 2) {
                    System.out.println("“Coming Soon.”");
                } 
                else if (featureChoice == 3) {
                    System.out.println("Exiting application early...");
                    input.close();
                    return;
                } 
                else {
                    System.out.println("Invalid navigation selected. Try again.");
                }
            }

            // Append compiled payload states to respective arrays for final summary mapping
            messageIDs[i] = msgID;
            messageHashes[i] = hash;
            recipients[i] = recipient;
            messagesText[i] = msgText;
        }

        // =================================================================
        // FINAL SUMMARY DATA PRINT REPORT
        // =================================================================
        System.out.println("\n--- Final Message Transmission Report Log ---");
        for (int i = 0; i < totalMessages; i++) {
            System.out.println("\n-------------------------------------------");
            System.out.println("Message Sequence Display order: " + (i + 1));
            System.out.println("Message ID: " + messageIDs[i]);
            System.out.println("Message Hash: " + messageHashes[i]);
            System.out.println("Recipient: " + recipients[i]);
            System.out.println("Message: " + messagesText[i]);
        }

        System.out.println("\n=================================================");
        System.out.println("Total accumulated messages successfully processed: " + accumulatedSentMessages);
        System.out.println("=================================================");
        
        input.close();
    }
}