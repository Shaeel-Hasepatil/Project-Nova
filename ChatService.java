package project_Nova.service;

public interface ChatService {

    void addUser(String name);

    void showUsers();

    void sendMessage(int senderId, int receiverId, String text);

    void showChatHistory();
}