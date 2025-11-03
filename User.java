import java.util.ArrayList;

public class User {
    protected String username;
    protected ArrayList<String> messages;

    public User(String username) {
        this.username = username;
        this.messages = new ArrayList<>();
    }

    public void sendMessage(String message) {
        messages.add(message);
    }

    public void printMessages() {
        System.out.println("Messages from " + username + ":");
        for (String message : messages) {
            System.out.println("  - " + message);
        }
        System.out.println();
    }

    public String filterMessage(String message) {
        // Replace bad words using regex
        // Examples: f*ck, b*tch, sh*t, etc.
        String filtered = message;
        filtered = filtered.replaceAll("(?i)\\b(f\\*?u\\*?c\\*?k|f\\*?u\\*?k)\\b", "***");
        filtered = filtered.replaceAll("(?i)\\b(b\\*?i\\*?t\\*?c\\*?h|b\\*?t\\*?c\\*?h)\\b", "***");
        filtered = filtered.replaceAll("(?i)\\b(s\\*?h\\*?i\\*?t|s\\*?h\\*?t)\\b", "***");
        filtered = filtered.replaceAll("(?i)\\bd\\*?a\\*?m\\*?n\\b", "***");
        filtered = filtered.replaceAll("(?i)\\bh\\*?e\\*?l\\*?l\\b", "***");
        return filtered;
    }

    public void analyzeMessage(String message) {
        System.out.println("  Analyzing: " + message);
        System.out.println("    Length: " + message.length());
        
        String[] words = message.trim().split("\\s+");
        int wordCount = message.trim().isEmpty() ? 0 : words.length;
        System.out.println("    Word count: " + wordCount);
        
        boolean startsWithCapital = !message.isEmpty() && Character.isUpperCase(message.charAt(0));
        System.out.println("    Starts with capital letter: " + startsWithCapital);
        System.out.println();
    }

    public String getUsername() {
        return username;
    }

    public ArrayList<String> getMessages() {
        return messages;
    }
}

