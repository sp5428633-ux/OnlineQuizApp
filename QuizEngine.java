// QuizEngine.java - Core logic for running the quiz

import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    private ArrayList<Question> questions;
    private char[] userAnswers;     
    private int score;
    private Scanner scanner;

    // Constructor
    public QuizEngine(ArrayList<Question> questions, Scanner scanner) {
        this.questions = questions;
        this.scanner = scanner;
        this.score = 0;
        this.userAnswers = new char[questions.size()];
    }

    // Start and run the quiz
    public void startQuiz() {
        if (questions.isEmpty()) {
            System.out.println("\n[!] No questions available to start the quiz.");
            return;
        }

        score = 0;
        System.out.println("\n========================================");
        System.out.println("         QUIZ STARTED - GOOD LUCK!      ");
        System.out.println("========================================");
        System.out.println("Total Questions : " + questions.size());
        System.out.println("Each correct answer = 1 mark");
        System.out.println("No negative marking");
        System.out.println("Enter A, B, C, or D for each answer.");
        System.out.println("----------------------------------------");

        // Loop through all questions
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            q.display(i + 1);

            char answer = getValidAnswer();   // validated input
            userAnswers[i] = answer;

            if (q.isCorrect(answer)) {
                score++;
                System.out.println("   --> Correct!");
            } else {
                System.out.println("   --> Wrong! Correct Answer: " + q.getCorrectAnswer());
            }
        }

        System.out.println("\n----------------------------------------");
        System.out.println("Quiz Complete! Calculating your result...");
    }

    // Get a valid answer input (A/B/C/D only)
    private char getValidAnswer() {
        while (true) {
            System.out.print("   Your Answer: ");
            try {
                String input = scanner.nextLine().trim().toUpperCase();

                if (input.length() == 1 && "ABCD".contains(input)) {
                    return input.charAt(0);
                } else {
                    System.out.println("   [!] Invalid input. Please enter A, B, C, or D.");
                }
            } catch (Exception e) {
                System.out.println("   [!] Input error. Try again.");
            }
        }
    }

    // Show final score and result
    public void showResult() {
        int total = questions.size();
        double percentage = (total > 0) ? ((double) score / total) * 100 : 0;

        System.out.println("\n========================================");
        System.out.println("              FINAL RESULT              ");
        System.out.println("========================================");
        System.out.println("Total Questions  : " + total);
        System.out.println("Correct Answers  : " + score);
        System.out.println("Wrong Answers    : " + (total - score));
        System.out.printf ("Percentage       : %.2f%%\n", percentage);
        System.out.println("----------------------------------------");

        // Grade logic
        if (percentage == 100) {
            System.out.println("Grade: A+ | OUTSTANDING! Perfect Score!");
        } else if (percentage >= 80) {
            System.out.println("Grade: A  | EXCELLENT! Great job!");
        } else if (percentage >= 60) {
            System.out.println("Grade: B  | GOOD! Keep it up!");
        } else if (percentage >= 40) {
            System.out.println("Grade: C  | AVERAGE. More practice needed.");
        } else {
            System.out.println("Grade: F  | FAILED. Please review the topics.");
        }

        System.out.println("========================================");
    }

    // Display detailed answer review
    public void showAnswerReview() {
        System.out.println("\n========================================");
        System.out.println("          DETAILED ANSWER REVIEW        ");
        System.out.println("========================================");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            char userAns = userAnswers[i];
            char correctAns = q.getCorrectAnswer();
            boolean correct = q.isCorrect(userAns);

            System.out.println("\nQ" + (i + 1) + ". " + q.getQuestionText());
            System.out.println("   Your Answer    : " + userAns + (correct ? " [CORRECT]" : " [WRONG]"));
            if (!correct) {
                System.out.println("   Correct Answer : " + correctAns);
            }
        }

        System.out.println("\n========================================");
    }

    // Getters
    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return questions.size();
    }
}
