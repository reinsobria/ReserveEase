public abstract class User {
    private String userId;
    private String fullName;
    private String username;
    private String password;

    public User(String userId, String fullName,
                String username, String password) {
        this.userId = userId;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUsername() {
        return username;
    }

    public boolean login(String password) {
        return this.password.equals(password);
    }

    public abstract void displayMenu();
}
