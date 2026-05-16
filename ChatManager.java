package project_Nova.service;

import project_Nova.model.*;

public class ChatManager implements ChatService {

    private User[] users = new User[100];
    private Message[] messages = new Message[100];

    private int userCount = 0;
    private int messageCount = 0;

    private int userCounter = 1;

    @Override
    public void addUser(String name) {
        if (userCount >= users.length) {
            System.out.println("User limit reached!");
            return;
        }

        User user = new User(userCounter++, name);
        users[userCount++] = user;

        System.out.println("User added successfully!");
    }

    @Override
    public void showUsers() {
        if (userCount == 0) {
            System.out.println("No users available.");
            return;
        }

        for (int i = 0; i < userCount; i++) {
            System.out.println(users[i].getUserId() + " - " + users[i].getName());
        }
    }

    @Override
    public void sendMessage(int senderId, int receiverId, String text) {
        try {
            User sender = findUser(senderId);
            User receiver = findUser(receiverId);

            if (messageCount >= messages.length) {
                System.out.println("Message storage full!");
                return;
            }

            Message msg = new Message(sender, receiver, text);
            messages[messageCount++] = msg;

            System.out.println("Message sent!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showChatHistory() {
        if (messageCount == 0) {
            System.out.println("No messages yet.");
            return;
        }

        for (int i = 0; i < messageCount; i++) {
            messages[i].displayMessage();
        }
    }

    // Helper method with exception
    private User findUser(int id) throws Exception {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId() == id) {
                return users[i];
            }
        }
        throw new Exception("User not found!");
    }
}