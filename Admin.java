public class Admin extends User {
    
    public Admin(String username) {
        super(username);
    }

    @Override
    public void sendMessage(String message) {
        messages.add("[ADMIN] " + message);
    }
}

