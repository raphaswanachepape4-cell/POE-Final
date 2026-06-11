/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.finalpoe3;
import java.util.Scanner;
import java.nio.file.*;
import org.json.*;


/**
 *
 * @author rapha
 */
public class FinalPOE3 {
    static Scanner scanner = new Scanner(System.in);
    final static int MAX = 100;
//Array list
    static String[] sentMessage = new String[MAX];
    static String[] disregardedMessage = new String[MAX];
    static String[] storedMessage = new String[MAX];
    static String[] messageHash = new String[MAX];
    static String[] messageId = new String[MAX];
    static String[] sender = new String[MAX];
    static String[] recipient = new String[MAX];

    static int sentCount = 0, disregardedCount = 0, storedCount = 0;
    static boolean found = false;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Sent Message");
            System.out.println("2. Disregarded Message");
            System.out.println("3. Load Stored Messages from JSON");
            System.out.println("4. Stored Messages Report");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1: inputSentMessages();
                break;
                case 2: inputDisregardedMessages(); 
                break;
                case 3: loadFromJSON("messages.json"); 
                break;
                case 4: storedMessagesMenu(); 
                break;
                case 5: System.out.println("Goodbye");
                break;
                default: System.out.println("Invalid choice");
            }
        } while(choice!= 5);
    }

    public static void storedMessagesMenu() {
        int subChoice;
        do {
            System.out.println("\n--- STORED MESSAGES MENU ---");
            System.out.println("a. Display sender + recipient of all stored");
            System.out.println("b. Display longest stored message");
            System.out.println("c. Search by Message ID");
            System.out.println("d. Delete message by Hash");
            System.out.println("e. Full report of all stored messages");
            System.out.println("f. Back to Main Menu");
            System.out.print("Enter choice: ");
            subChoice = scanner.next().charAt(0);
            scanner.nextLine();

            switch(subChoice) {
                case 'a': displaySenderRecipient(); 
                break;
                case 'b': displayLongestMessage();
                break;
                case 'c': searchByMessageID();
                break;
                case 'd': deleteByHash(); 
                break;
                case 'e': fullReport(); 
                break;
                case 'f': break;
                default: System.out.println("Invalid choice");
            }
        } while(subChoice!= 'f');
    }

    // === 1. INPUT SENT MESSAGES ===
    public static void inputSentMessages() {
        if(sentCount >= MAX) {
            System.out.println("Sent message array is full!");
            return;
        }
        System.out.print("Enter Sender: ");
        sender[sentCount] = scanner.nextLine();
        System.out.print("Enter Recipient: ");
        recipient[sentCount] = scanner.nextLine();
        System.out.print("Enter Message: ");
        sentMessage[sentCount] = scanner.nextLine();
        System.out.print("Enter Message ID: ");
        messageId[sentCount] = scanner.nextLine();
        System.out.print("Enter Message Hash: ");
        messageHash[sentCount] = scanner.nextLine();

        sentCount++;
        System.out.println("Sent message saved!");
    }

    //INPUT DISREGARDED MESSAGES
    public static void inputDisregardedMessages() {
        if(disregardedCount >= MAX) {
            System.out.println("Disregarded message array is full!");
            return;
        }
        System.out.print("Enter Sender: ");
        sender[disregardedCount] = scanner.nextLine();
        System.out.print("Enter Recipient: ");
        recipient[disregardedCount] = scanner.nextLine();
        System.out.print("Enter Message to disregard: ");
        disregardedMessage[disregardedCount] = scanner.nextLine();
        System.out.print("Enter Message ID: ");
        messageId[disregardedCount] = scanner.nextLine();
        System.out.print("Enter Message Hash: ");
        messageHash[disregardedCount] = scanner.nextLine();

        disregardedCount++;
        System.out.println("Disregarded message saved!");
    }

    //LOAD FROM JSON FILE 
    public static void loadFromJSON(String filename) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filename)));
            JSONArray jsonArray = new JSONArray(content);

            storedCount = 0; // reset before loading
            for(int i = 0; i < jsonArray.length() && storedCount < MAX; i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                sender[storedCount] = obj.optString("sender", "Unknown");
                recipient[storedCount] = obj.optString("recipient", "Unknown");
                storedMessage[storedCount] = obj.optString("message", "");
                messageId[storedCount] = obj.optString("messageId", "ID" + storedCount);
                messageHash[storedCount] = obj.optString("messageHash", "Hash" + storedCount);

                storedCount++;
            }
            System.out.println(storedCount + " messages loaded from " + filename);

        } catch (Exception e) {
            System.out.println("Error loading JSON file: " + e.getMessage());
            System.out.println("Make sure 'messages.json' exists in your project folder.");
        }
    }

//Display sender and recipient of all stored messages
    public static void displaySenderRecipient() {
        if(storedCount == 0) { System.out.println("No stored messages."); return; }
        System.out.printf("Sender", "Recipient");
        for(int i = 0; i < storedCount; i++) {
            System.out.printf(sender[i], recipient[i]);
        }
    }
//Display the longest Stored message
    public static void displayLongestMessage() {
        if(storedCount == 0) { System.out.println("No messages stored"); return; }
        int maxIndex = 0;
        for(int i = 1; i < storedCount; i++) {
            if(storedMessage[i].length() > storedMessage[maxIndex].length()) {
                maxIndex = i;
            }
        }
        System.out.println("Longest message: " + storedMessage[maxIndex]);
        System.out.println("Length: " + storedMessage[maxIndex].length());
    }
//Search for message ID
    public static void searchByMessageID() {
        found = false;
        System.out.print("Enter Message ID to search: ");
        String id = scanner.nextLine();
        for(int i = 0; i < storedCount; i++) {
            if(messageId[i].equalsIgnoreCase(id)) {
                System.out.println("Sender: " + sender[i]);
                System.out.println("Recipient: " + recipient[i]);
                System.out.println("Message: " + storedMessage[i]);
                found = true;
            }
        }
        if(!found){ System.out.println("Message ID not found"); }
    }
//Delete a message using message hash
    public static void deleteByHash() {
        System.out.print("Enter Hash to delete: ");
        String hash = scanner.nextLine();
        for(int i = 0; i < storedCount; i++) {
            if(messageHash[i].equals(hash)) {
                for(int j = i; j < storedCount - 1; j++) {
                    storedMessage[j] = storedMessage[j+1];
                    messageHash[j] = messageHash[j+1];
                    messageId[j] = messageId[j+1];
                    sender[j] = sender[j+1];
                    recipient[j] = recipient[j+1];
                }
                storedCount--;
                System.out.println("Message deleted");
                return;
            }
        }
        System.out.println("Hash not found");
    }
//full report
    public static void fullReport() {
        if(storedCount == 0) { System.out.println("No stored messages."); return; }
        System.out.printf("ID", "Sender", "Recipient", "Message", "Hash");
        for(int i = 0; i < storedCount; i++) {
            String msg = storedMessage[i];
            if(msg.length() > 28) msg = msg.substring(0, 28) + "...";
              System.out.println(messageId[i], sender[i], recipient[i], msg, messageHash[i]);
        }
    }
}

