import java.util.ArrayList;

public class ChatSystem {
    public static void main(String[] args) {
        // Part 3: Create ArrayList<User> and add multiple users
        ArrayList<User> users = new ArrayList<>();
        
        User u1 = new User("Alice");
        User u2 = new User("Bob");
        Admin a1 = new Admin("Moderator");
        
        users.add(u1);
        users.add(u2);
        users.add(a1);
        
        // Simulate a chat: let each user send several messages
        u1.sendMessage("Hello everyone");
        u1.sendMessage("How are you doing today?");
        
        u2.sendMessage("This chat is bad but fun");
        u2.sendMessage("I hope everyone is having a good time");
        
        a1.sendMessage("Please follow the rules");
        a1.sendMessage("Keep the conversation respectful");
        
        // Print all messages from each user
        System.out.println("=== All Messages ===");
        u1.printMessages();
        u2.printMessages();
        a1.printMessages();
        
        // Filter messages from bad words
        System.out.println("=== Filtered Messages ===");
        for (User user : users) {
            System.out.println("Filtered messages from " + user.getUsername() + ":");
            for (String message : user.getMessages()) {
                String filtered = user.filterMessage(message);
                System.out.println("  Original: " + message);
                System.out.println("  Filtered: " + filtered);
            }
            System.out.println();
        }
        
        // Run analysis for each message
        System.out.println("=== Message Analysis ===");
        for (User user : users) {
            System.out.println("Analysis for " + user.getUsername() + ":");
            for (String message : user.getMessages()) {
                user.analyzeMessage(message);
            }
        }
    }
}

