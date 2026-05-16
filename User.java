package project_Nova.model;

public class User extends Person {

    private int userId;

    public User(int userId, String name) {
        super(name); // using super
        this.userId = userId; // using this
    }

    public int getUserId() {
        return userId;
    }

    @Override
    public String getName() {
        return "User: " + super.getName(); // overriding
    }
}