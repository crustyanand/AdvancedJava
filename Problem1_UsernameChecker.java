import java.util.*;

public class Problem1_UsernameChecker {

    static class UsernameSystem {

        private HashMap<String, Integer> usernameToUserId = new HashMap<>();
        private HashMap<String, Integer> attemptFrequency = new HashMap<>();

        public void addUser(String username, int userId) {
            usernameToUserId.put(username, userId);
        }

        public boolean checkAvailability(String username) {
            attemptFrequency.put(username, attemptFrequency.getOrDefault(username, 0) + 1);
            return !usernameToUserId.containsKey(username);
        }

        public List<String> suggestAlternatives(String username) {
            List<String> suggestions = new ArrayList<>();

            for (int i = 1; i <= 3; i++) {
                suggestions.add(username + i);
            }

            suggestions.add(username.replace("_", "."));

            return suggestions;
        }

        public String getMostAttempted() {
            String mostAttempted = "";
            int maxAttempts = 0;

            for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {
                if (entry.getValue() > maxAttempts) {
                    maxAttempts = entry.getValue();
                    mostAttempted = entry.getKey();
                }
            }

            return mostAttempted + " (" + maxAttempts + " attempts)";
        }
    }

    public static void main(String[] args) {

        UsernameSystem system = new UsernameSystem();

        system.addUser("john_doe", 1);
        system.addUser("admin", 2);
        system.addUser("alice", 3);

        System.out.println("Check john_doe: " + system.checkAvailability("john_doe"));
        System.out.println("Check jane_smith: " + system.checkAvailability("jane_smith"));

        System.out.println("\nSuggestions for john_doe:");
        for (String s : system.suggestAlternatives("john_doe")) {
            System.out.println(s);
        }

        system.checkAvailability("admin");
        system.checkAvailability("admin");
        system.checkAvailability("admin");

        System.out.println("\nMost attempted username: " + system.getMostAttempted());
    }
}