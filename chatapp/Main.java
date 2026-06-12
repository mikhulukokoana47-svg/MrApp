package chatapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Object Message;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String firstName;
        String lastName;
        String username;
        String password;
        String phone;

        System.out.println("===== REGISTRATION =====");

        // FIRST NAME VALIDATION
        while (true) {

            System.out.print("Enter First Name: ");
            firstName = scanner.nextLine();

            if (firstName.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println(
                        "First name must contain letters only."
                );
            }
        }

        // LAST NAME VALIDATION
        while (true) {

            System.out.print("Enter Last Name: ");
            lastName = scanner.nextLine();

            if (lastName.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println(
                        "Last name must contain letters only."
                );
            }
        }

        // USERNAME VALIDATION
        while (true) {

            System.out.print("Enter Username: ");
            username = scanner.nextLine();

            if (username.contains("_")
                    && username.length() <= 5) {

                System.out.println(
                        "Username successfully captured."
                );

                break;

            } else {

                System.out.println(
                        "Username is not correctly formatted; "
                        + "please ensure that your username "
                        + "contains an underscore and is no "
                        + "more than five characters in length."
                );
            }
        }

        // PASSWORD VALIDATION
        while (true) {

            System.out.print("Enter Password: ");
            password = scanner.nextLine();

            Register temp;
            temp = new Register(
                    firstName,
                    lastName,
                    username,
                    password,
                    ""
            );

            if (temp.checkPasswordComplexity()) {

                System.out.println(
                        "Password successfully captured."
                );

                break;

            } else {

                System.out.println(
                        "Password is not correctly formatted; "
                        + "please ensure that the password "
                        + "contains at least eight characters, "
                        + "a capital letter, a number, and "
                        + "a special character."
                );
            }
        }

        // PHONE VALIDATION
        while (true) {

            System.out.print(
                    "Enter SA Cell Number (+27): "
            );

            phone = scanner.nextLine();

            Register temp;
            temp = new Register(
                    firstName,
                    lastName,
                    username,
                    password,
                    phone
            );

            if (temp.checkCellPhoneNumber()) {

                System.out.println(
                        "Cell phone number successfully added."
                );

                break;

            } else {

                System.out.println(
                        "Cell phone number incorrectly formatted "
                        + "or does not contain international code."
                );
            }
        }

        // FINAL REGISTER OBJECT
        Register register;
        register = new Register(
                firstName,
                lastName,
                username,
                password,
                phone
        );

        System.out.println(
                "\nUser registered successfully."
        );

        // LOGIN SECTION
        System.out.println("\n===== LOGIN =====");

        Login login = new Login(register);

        boolean loggedIn = false;

        while (!loggedIn) {

            System.out.print("Enter Username: ");
            String loginUsername =
                    scanner.nextLine();

            System.out.print("Enter Password: ");
            String loginPassword =
                    scanner.nextLine();

            loggedIn =
                    login.loginUser(
                            loginUsername,
                            loginPassword
                    );

            System.out.println(
                    login.returnLoginStatus(loggedIn)
            );
        }

        // QUICKCHAT
        System.out.println(
                "\nWelcome to QuickChat."
        );

        System.out.print(
                "How many messages do you want to send? "
        );

        int numMessages =
                Integer.parseInt(
                        scanner.nextLine()
                );

        int count = 0;

        while (count < numMessages) {

            count++;

            System.out.println(
                    "\n===== MESSAGE "
                    + count
                    + " ====="
            );

            Message msg;
            msg = new Message(count, scanner);

            // RECIPIENT VALIDATION
            while (true) {

                System.out.print(
                        "Enter recipient number: "
                );

                String recipient =
                        scanner.nextLine();

                String result =
                        msg.checkRecipientCell(
                                recipient
                        );

                System.out.println(result);

                if (result.equals(
                        "Cell number accepted."
                )) {

                    msg.setRecipient(recipient);
                    break;
                }
            }

            // MESSAGE VALIDATION
            while (true) {

                System.out.print(
                        "Enter message: "
                );

                String text =
                        scanner.nextLine();

                if (text.length() <= 250) {

                    msg.setMessageText(text);

                    System.out.println(
                            "Message captured."
                    );

                    break;

                } else {

                    System.out.println(
                            "Message exceeds 250 characters."
                    );
                }
            }

            // CREATE HASH
            System.out.println(
                    "Message Hash: "
                    + msg.createMessageHash()
            );

            // SEND MESSAGE
            System.out.println(
                    msg.sentMessage()
            );
        }

        // FINAL REPORT
        System.out.println(
                "\n===== REPORT ====="
        );

        System.out.println(
                Message.printMessages()
        );

        System.out.println(Message.returnTotalMessages()
                + "Total messages sent: "
        );
    }
}

import java.util.ArrayList;
import java.util.Scanner;

class SimpleMessageApp {
    
    // Arrays to store data
    private static final ArrayList<String> sentMessages = new ArrayList<>();
    private static final ArrayList<String> disregardedMessages = new ArrayList<>();
    private static final ArrayList<String> storedMessages = new ArrayList<>();
    private static final ArrayList<String> messageHashes = new ArrayList<>();
    private static final ArrayList<String> messageIds = new ArrayList<>();
    
    private static final ArrayList<String> storedRecipients = new ArrayList<>();
    private static final ArrayList<String> storedMessageTexts = new ArrayList<>();
    
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {  // <-- MAIN METHOD RIGHT HERE
        System.out.println("=== Message Management System ===\n");
        
        // Load test data
        loadTestData();
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch(choice) {
                case 1 -> sendNewMessage();
                case 2 -> viewSentMessages();
                case 3 -> viewDisregardedMessages();
                case 4 -> storedMessagesMenu();
                case 5 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Send New Message");
        System.out.println("2. View Sent Messages");
        System.out.println("3. View Disregarded Messages");
        System.out.println("4. Stored Messages Operations");
        System.out.println("5. Exit");
    }
    
    private static void loadTestData() {
        System.out.println("Loading test data...");
        
        // Test Data Message 1 (Sent)
        String msg1 = "Did you get the cake?";
        sentMessages.add(msg1);
        messageHashes.add(generateHash(msg1));
        messageIds.add(generateId());
        
        // Test Data Message 2 (Stored)
        String msg2 = "Where are you? You are late! I have asked you to be on time.";
        storedMessages.add(msg2);
        storedRecipients.add("+27838884567");
        storedMessageTexts.add(msg2);
        messageHashes.add(generateHash(msg2));
        messageIds.add(generateId());
        
        // Test Data Message 3 (Disregard)
        String msg3 = "Yohoooo, I am at your gate.";
        disregardedMessages.add(msg3);
        messageHashes.add(generateHash(msg3));
        messageIds.add(generateId());
        
        // Test Data Message 4 (Sent - from Developer)
        String msg4 = "It is dinner time!";
        sentMessages.add(msg4);
        messageHashes.add(generateHash(msg4));
        messageIds.add(generateId());
        
        // Test Data Message 5 (Stored)
        String msg5 = "Ok, I am leaving without you.";
        storedMessages.add(msg5);
        storedRecipients.add("+27838884567");
        storedMessageTexts.add(msg5);
        messageHashes.add(generateHash(msg5));
        messageIds.add(generateId());
        
        System.out.println("Test data loaded successfully!");
        System.out.println("Sent messages: " + sentMessages.size());
        System.out.println("Stored messages: " + storedMessages.size());
        System.out.println("Disregarded messages: " + disregardedMessages.size());
    }
    
    private static void sendNewMessage() {
        System.out.println("\n=== Send New Message ===");
        System.out.print("Enter recipient: ");
        String recipient = scanner.nextLine();
        System.out.print("Enter message: ");
        String message = scanner.nextLine();
        System.out.print("Enter flag (Sent/Stored/Disregard): ");
        String flag = scanner.nextLine();
        
        String msgId = generateId();
        String msgHash = generateHash(message);
        
        if (flag.equalsIgnoreCase("Sent")) {
            sentMessages.add(message);
            System.out.println("Message sent!");
        } else if (flag.equalsIgnoreCase("Stored")) {
            storedMessages.add(message);
            storedRecipients.add(recipient);
            storedMessageTexts.add(message);
            System.out.println("Message stored!");
        } else if (flag.equalsIgnoreCase("Disregard")) {
            disregardedMessages.add(message);
            System.out.println("Message disregarded!");
        }
        
        messageHashes.add(msgHash);
        messageIds.add(msgId);
        
        System.out.println("Message ID: " + msgId);
        System.out.println("Message Hash: " + msgHash);
    }
    
    private static void viewSentMessages() {
        System.out.println("\n=== Sent Messages ===");
        if (sentMessages.isEmpty()) {
            System.out.println("No sent messages.");
        } else {
            for (int i = 0; i < sentMessages.size(); i++) {
                System.out.println((i+1) + ". " + sentMessages.get(i));
            }
        }
    }
    
    private static void viewDisregardedMessages() {
        System.out.println("\n=== Disregarded Messages ===");
        if (disregardedMessages.isEmpty()) {
            System.out.println("No disregarded messages.");
        } else {
            for (int i = 0; i < disregardedMessages.size(); i++) {
                System.out.println((i+1) + ". " + disregardedMessages.get(i));
            }
        }
    }
    
    private static void storedMessagesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== STORED MESSAGES MENU ===");
            System.out.println("a. Display sender and recipient of all stored messages");
            System.out.println("b. Display the longest stored message");
            System.out.println("c. Search for a message ID");
            System.out.println("d. Search for all messages for a particular recipient");
            System.out.println("e. Delete a message using message hash");
            System.out.println("f. Display full report of all stored messages");
            System.out.println("g. Back to Main Menu");
            System.out.print("Enter choice: ");
            
            String choice = scanner.nextLine().toLowerCase();
            
            switch(choice) {
                case "a" -> displayStoredMessagesSummary();
                case "b" -> displayLongestStoredMessage();
                case "c" -> searchByMessageId();
                case "d" -> searchByRecipient();
                case "e" -> deleteByHash();
                case "f" -> displayFullReport();
                case "g" -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void displayStoredMessagesSummary() {
        System.out.println("\n=== Stored Messages Summary ===");
        for (int i = 0; i < storedMessages.size(); i++) {
            System.out.println("Sender: System | Recipient: " + storedRecipients.get(i));
        }
    }
    
    private static void displayLongestStoredMessage() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        
        String longest = storedMessages.get(0);
        int longestIndex = 0;
        
        for (int i = 1; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).length() > longest.length()) {
                longest = storedMessages.get(i);
                longestIndex = i;
            }
        }
        
        System.out.println("\n=== Longest Stored Message ===");
        System.out.println("Recipient: " + storedRecipients.get(longestIndex));
        System.out.println("Message: " + longest);
        System.out.println("Length: " + longest.length() + " characters");
    }
    
    private static void searchByMessageId() {
        System.out.print("Enter Message ID to search: ");
        String searchId = scanner.nextLine();
        System.out.println("\nSearching for Message ID: " + searchId);
        
        boolean found = false;
        for (int i = 0; i < messageIds.size(); i++) {
            if (messageIds.get(i).equals(searchId) && i < storedMessages.size()) {
                System.out.println("Found! Recipient: " + storedRecipients.get(i));
                System.out.println("Message: " + storedMessages.get(i));
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Message ID not found.");
        }
    }
    
    private static void searchByRecipient() {
        System.out.print("Enter recipient phone number: ");
        String recipient = scanner.nextLine();
        System.out.println("\nMessages for recipient: " + recipient);
        
        boolean found = false;
        for (int i = 0; i < storedRecipients.size(); i++) {
            if (storedRecipients.get(i).equals(recipient)) {
                System.out.println("[Stored] " + storedMessages.get(i));
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No messages found for this recipient.");
        }
    }
    
    private static void deleteByHash() {
        System.out.print("Enter message hash to delete: ");
        String hash = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash) && i < storedMessages.size()) {
                String deletedMessage = storedMessages.get(i);
                storedMessages.remove(i);
                storedRecipients.remove(i);
                storedMessageTexts.remove(i);
                System.out.println("Successfully deleted message: \"" + deletedMessage + "\"");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Message with hash " + hash + " not found.");
        }
    }
    
    private static void displayFullReport() {
        System.out.println("\n=========================================");
        System.out.println("COMPLETE STORED MESSAGES REPORT");
        System.out.println("=========================================");
        
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages to display.");
            return;
        }
        
        for (int i = 0; i < storedMessages.size(); i++) {
            System.out.println("\n--- Message " + (i + 1) + " ---");
            System.out.println("Message Hash: " + messageHashes.get(i));
            System.out.println("Message ID: " + messageIds.get(i));
            System.out.println("Recipient: " + storedRecipients.get(i));
            System.out.println("Message: " + storedMessages.get(i));
            System.out.println("-----------------------------------------");
        }
    }
    
    private static String generateHash(String message) {
        return Integer.toHexString((int) (message.hashCode() + System.currentTimeMillis()));
    }
    
    private static String generateId() {
        return "MSG" + System.currentTimeMillis() + (int)(Math.random() * 1000);
    }
}