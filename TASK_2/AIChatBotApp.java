import java.util.*;

class ChatBot {
    private Map<String, String> knowledgeBase;

    // Constructor
    public ChatBot() {
        knowledgeBase = new HashMap<>();
        loadKnowledgeBase();
    }

    private void loadKnowledgeBase() {
        knowledgeBase.put("hi", "Hey there! How’s it going?");
        knowledgeBase.put("hello", "Hello! What’s up?");
        knowledgeBase.put("Fine", "Thats great,so how can i hep you");
        knowledgeBase.put("how are you", "I’m doing great! Thanks for asking. How about you?");
        knowledgeBase.put("your name", "I’m your personal chatbot Hunter!");
        knowledgeBase.put("what is java",
                "Java is an object-oriented programming language used for building different types of applications.");
        knowledgeBase.put("who made you", "I was coded by a Java developer — Yash!");
        knowledgeBase.put("bye", "See you soon! Take care.");
        knowledgeBase.put("thank you", "No problem! Glad I could help.");

    }

    public String getResponse(String userInput) {
        userInput = userInput.toLowerCase().trim();

        if (userInput.contains("time")) {
            return "Current time is: " + java.time.LocalTime.now();
        }

        for (String key : knowledgeBase.keySet()) {
            if (userInput.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        return "I'm sorry, I don't understand that yet.";
    }
}

public class AIChatBotApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatBot bot = new ChatBot();

        System.out.println(" Welcome to the Java AI Chatbot!");
        System.out.println("Type 'exit' anytime to end the chat.");
        System.out.println("--------------------------------------");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit")) {
                System.out.println("Bot: Goodbye! 👋");
                break;
            }

            String response = bot.getResponse(input);
            System.out.println("Bot: " + response);
        }

        scanner.close();
    }
}
