package project_Nova.model;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Message {

    private User sender;
    private User receiver;
    private String text;
    private Date time;

    private static final SimpleDateFormat FORMATTER =
            new SimpleDateFormat("hh:mm a dd/MM/yyyy");

    // Constructor 1
    public Message(User sender, User receiver, String text) {
        this(sender, receiver, text, new Date()); // constructor chaining
    }

    // Constructor 2 (Overloading)
    public Message(User sender, User receiver, String text, Date time) {
        this.sender = sender;
        this.receiver = receiver;
        this.text = text;
        this.time = time;
    }

    public void displayMessage() {
        System.out.println(sender.getName() + " -> " +
                receiver.getName() + " : " + text +
                " [" + FORMATTER.format(time) + "]");
    }
}