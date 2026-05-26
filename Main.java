// Main.java - Entry point with menu-driven interface

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static QuestionBank questionBank;
    private static QuizEngine quizEngine;
    private static boolean quizCompleted = false;

    public static void main(String[] args) {

        printWelcomeBanner();

        // Load questions from file (or defaults)
        questionBank = new QuestionBank();

        boolean running = true;

        while (running) {
            printMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    startQuiz();
                    break;

                case 2:
                    showResult();
                    break;
                case 3:
                    showAnswerReview();
                    break;
                case 4:
                    showInstructions();
                    break;
                case 5:
                    running = false;
                    System.out.println("\nThank you for using the Online Quiz App! Goodbye!\n");
                    break;
                default:
                    System.out.println("[!] Invalid choice. Please enter a number from 1 to 6.");
            }
        }

        scanner.close();
    }

    // -----------------------------------------------
    // MENU OPTIONS
    // -----------------------------------------------
    // Option 1: Start the quiz
    private static void startQuiz() {
        System.out.println("\nAre you ready to start the quiz? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            quizEngine = new QuizEngine(questionBank.getQuestions(), scanner);
            quizEngine.startQuiz();
            quizEngine.showResult();
            quizCompleted = true;
        } else {
            System.out.println("Quiz cancelled. Returning to main menu.");
        }
    }

    // Option 2: Show result of last quiz
    private static void showResult() {
        if (!quizCompleted || quizEngine == null) {
            System.out.println("\n[!] You haven't taken any quiz yet. Please start a quiz first.");
        } else {
            quizEngine.showResult();
        }
    }

    // Option 3: Show correct/wrong answer review
    private static void showAnswerReview() {
        if (!quizCompleted || quizEngine == null) {
            System.out.println("\n[!] No quiz data found. Please take the quiz first.");
        } else {
            quizEngine.showAnswerReview();
        }
    }

    // Option 4: Show instructions
    private static void showInstructions() {
        System.out.println("\n========================================");
        System.out.println("            HOW TO USE                  ");
        System.out.println("========================================");
        System.out.println("1. Select 'Start Quiz' from the menu.");
        System.out.println("2. Read each question carefully.");
        System.out.println("3. Type A, B, C, or D and press Enter.");
        System.out.println("4. After all questions, your score is shown.");
        System.out.println("5. Use 'Show Result' to see score again.");
        System.out.println("6. Use 'Answer Review' to see right/wrong.");
        System.out.println("7. Questions are stored in questions.txt.");
        System.out.println("----------------------------------------");
        System.out.println("GRADING:");
        System.out.println("  A+ : 100%          (Outstanding)");
        System.out.println("  A  : 80% - 99%     (Excellent)");
        System.out.println("  B  : 60% - 79%     (Good)");
        System.out.println("  C  : 40% - 59%     (Average)");
        System.out.println("  F  : Below 40%     (Failed)");
        System.out.println("========================================");
    }

    // -----------------------------------------------
    // HELPER METHODS
    // -----------------------------------------------
    // Print the welcome banner
    private static void printWelcomeBanner() {
        System.out.println("========================================");
        System.out.println("      ONLINE QUIZ APPLICATION           ");
        System.out.println("                                        ");
        System.out.println("========================================");
        System.out.println("  Test your Java knowledge with MCQs!  ");
        System.out.println("========================================\n");
    }

    // Print the main menu
    private static void printMenu() {
        System.out.println("\n-------- MAIN MENU --------");
        System.out.println("1. Start Quiz");
        System.out.println("2. Show Last Result");
        System.out.println("3. Answer Review (Correct/Wrong)");
        System.out.println("4. Instructions");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-6): ");
    }

    // Get a valid menu choice from the user
    private static int getMenuChoice() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1; // invalid, will show error in switch
        }
    }
}
