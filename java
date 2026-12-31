import java.util.Scanner;

public class AIChatbotAssistant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String message;

        System.out.println("===== AI CHATBOT ASSISTANT =====");
        System.out.println("Chatbot: Hello! How can I help you?");
        System.out.println("Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            message = sc.nextLine().toLowerCase();

            if (message.contains("hello") || message.contains("hi")) {
                System.out.println("Chatbot: Hello! Nice to meet you.");
            }
            else if (message.contains("name")) {
                System.out.println("Chatbot: I am your AI Chatbot Assistant.");
            }
            else if (message.contains("how are you")) {
                System.out.println("Chatbot: I am fine. How are you?");
            }
            else if (message.contains("java")) {
                System.out.println("Chatbot: Java is a popular programming language.");
            }
            else if (message.contains("help")) {
                System.out.println("Chatbot: Sure! Tell me what you need help with.");
            }
            else if (message.contains("bye")) {
                System.out.println("Chatbot: Goodbye! Have a nice day.");
                break;
            }
            else {
                System.out.println("Chatbot: Sorry, I don't understand. Please try again.");
            }
        }

        sc.close();
    }
}
