package project_Nova.main;

// TO DO - Use Formatter for Local Date time
//introduce chats between two people at once - like whatsapp.
import java.util.Scanner;
import project_Nova.service.ChatManager;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ChatManager manager = new ChatManager();

        while (true) {

            System.out.println("\n=== 💬 ChatNova ===");
            System.out.println("1. Add User");
            System.out.println("2. Show Users");
            System.out.println("3. Send Message");
            System.out.println("4. Show Chat History");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    manager.addUser(name);
                    break;

                case 2:
                    manager.showUsers();
                    break;

                case 3:
                    try {
                        System.out.print("Sender ID: ");
                        int sender = sc.nextInt();

                        System.out.print("Receiver ID: ");
                        int receiver = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter message: ");
                        String msg = sc.nextLine();

                        manager.sendMessage(sender, receiver, msg);

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        sc.nextLine();
                    }
                    break;

                case 4:
                    manager.showChatHistory();
                    break;

                case 5:
                    System.out.println("Exiting ChatNova...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}