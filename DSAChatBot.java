import java.util.*;

public class DSAChatBot {
    public static void main(String[] args) {
        // Create a scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Data structures for chatbot functionality
        HashMap<String, String> responseMap = new HashMap<>();    // Fast lookup for responses
        Stack<String> undoStack = new Stack<>();                    // To support undo feature
        ArrayList<String> chatHistory = new ArrayList<>();          // To store complete conversation log

        // Load predefined responses into the map
        loadResponses(responseMap);

        // Display instructions to the user
        System.out.println("ChatBot (type 'exit' to quit, 'undo' to undo, 'history' to see all messages):");

        // Main chat loop
        while (true) {
            // Prompt the user for input and convert it to lower case
            System.out.print("You: ");
            String userInput = scanner.nextLine().toLowerCase();

            // Check if the user wants to exit
            if (userInput.equals("exit")) {
                break;
            }

            // Process the undo command
            if (userInput.equals("undo")) {
                if (!undoStack.isEmpty()) {
                    System.out.println("Undo: " + undoStack.pop());
                } else {
                    System.out.println("Nothing to undo.");
                }
                continue; // Skip further processing for undo
            }

            // Process the history command
            if (userInput.equals("history")) {
                System.out.println("📜 Chat History:");
                for (String line : chatHistory) {
                    System.out.println(line);
                }
                continue; // Skip further processing for history
            }

            // Obtain the bot's response using an exact match or fallback to keyword matching
            String botResponse = responseMap.getOrDefault(userInput, getClosestMatch(userInput, responseMap));

            // Print the bot's response
            System.out.println("Bot: " + botResponse);

            // Store both user's input and bot's response in our history structures
            undoStack.push("You: " + userInput);
            undoStack.push("Bot: " + botResponse);
            chatHistory.add("You: " + userInput);
            chatHistory.add("Bot: " + botResponse);
        }

        // Clean up the scanner
        scanner.close();
    }

    // Fills the response map with predefined responses
    static void loadResponses(HashMap<String, String> map) {
        map.put("hello", "Hi there!");
        map.put("how are you", "I'm just a bot, but I'm fine!");
        map.put("bye", "Goodbye!");
        map.put("your name", "I'm DSAChatBot.");
        map.put("help", "You can type 'hello', 'bye', or 'how are you'.");
    }

    // Searches for a keyword match in the user's input for a fallback response
    static String getClosestMatch(String input, HashMap<String, String> map) {
        for (String key : map.keySet()) {
            if (input.contains(key)) {
                return map.get(key);
            }
        }
        return "Sorry, I don't understand that.";
    }
}
