import java.util.*;
import java.time.*;

class AdvancedChatBot {

    static Scanner sc = new Scanner(System.in);
    static String userName = "";

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   🤖 Welcome to AI ChatBot");
        System.out.println("=================================");
        System.out.println("Type 'help' to see commands.");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.equals("bye")) {
                System.out.println("Bot: Goodbye " + userName + "! Have a nice day 😊");
                break;
            }

            respond(input);
        }
    }

    public static void respond(String input) {

        if (input.contains("hello") || input.contains("hi")) {
            System.out.println("Bot: Hello! What is your name?");
            userName = sc.nextLine();
            System.out.println("Bot: Nice to meet you, " + userName + "!");
        }

        else if (input.contains("how are you")) {
            System.out.println("Bot: I'm functioning perfectly! Thanks for asking.");
        }

        else if (input.contains("your name")) {
            System.out.println("Bot: I am an Advanced Java ChatBot.");
        }

        else if (input.contains("time")) {
            LocalTime time = LocalTime.now();
            System.out.println("Bot: Current time is " + time);
        }

        else if (input.contains("date")) {
            LocalDate date = LocalDate.now();
            System.out.println("Bot: Today's date is " + date);
        }

        else if (input.contains("calculator")) {
            calculator();
        }

        else if (input.contains("course")) {
            System.out.println("Bot: We offer Java, Python, Web Development and AI courses.");
        }

        else if (input.contains("help")) {
            showHelp();
        }

        else {
            System.out.println("Bot: Sorry, I don't understand that. Type 'help' for options.");
        }
    }

    public static void calculator() {
        System.out.println("Bot: Simple Calculator");
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();
        sc.nextLine();  // clear buffer

        double result = 0;

        switch (op) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/': 
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Bot: Cannot divide by zero!");
                    return;
                }
                break;
            default:
                System.out.println("Bot: Invalid operator!");
                return;
        }

        System.out.println("Bot: Result = " + result);
    }

    public static void showHelp() {
        System.out.println("\nAvailable Commands:");
        System.out.println("- hello / hi");
        System.out.println("- how are you");
        System.out.println("- your name");
        System.out.println("- time");
        System.out.println("- date");
        System.out.println("- calculator");
        System.out.println("- course");
        System.out.println("- bye\n");
    }
}