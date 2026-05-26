// QuestionBank.java - Manages the collection of questions

import java.util.ArrayList;

public class QuestionBank {

    private ArrayList<Question> questions;

    // Constructor - loads questions from file or defaults
    public QuestionBank() {
        questions = new ArrayList<>();
        loadQuestions();
    }

    // Load from file; if file missing, use defaults and save them
    private void loadQuestions() {
        if (FileHandler.questionFileExists()) {
            questions = FileHandler.loadQuestions();
        }

        // If file had no valid questions, use default set
        if (questions.isEmpty()) {
            loadDefaultQuestions();
            FileHandler.saveQuestions(questions); // save defaults to file
        }
    }

    // Hard-coded default questions (Java-related)
    private void loadDefaultQuestions() {
        System.out.println("[INFO] Loading default Java quiz questions...");

        questions.add(new Question(
            "Which keyword is used to define a class in Java?",
            new String[]{"define", "class", "object", "struct"},
            'B'
        ));

        questions.add(new Question(
            "What is the size of int data type in Java?",
            new String[]{"8 bits", "16 bits", "32 bits", "64 bits"},
            'C'
        ));

        questions.add(new Question(
            "Which method is the entry point of a Java program?",
            new String[]{"start()", "run()", "main()", "init()"},
            'C'
        ));

        questions.add(new Question(
            "Which of the following is NOT an OOP principle?",
            new String[]{"Encapsulation", "Polymorphism", "Compilation", "Inheritance"},
            'C'
        ));

        questions.add(new Question(
            "What does JVM stand for?",
            new String[]{"Java Virtual Machine", "Java Variable Method", "Java Verified Module", "Java Visual Manager"},
            'A'
        ));

        questions.add(new Question(
            "Which collection allows duplicate elements and maintains order?",
            new String[]{"Set", "Map", "ArrayList", "HashSet"},
            'C'
        ));

        questions.add(new Question(
            "Which exception is thrown when dividing by zero in Java?",
            new String[]{"NullPointerException", "ArithmeticException", "NumberFormatException", "ArrayIndexOutOfBoundsException"},
            'B'
        ));

        questions.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"implements", "inherits", "extends", "super"},
            'C'
        ));

        questions.add(new Question(
            "What is the default value of a boolean variable in Java?",
            new String[]{"true", "false", "0", "null"},
            'B'
        ));

        questions.add(new Question(
            "Which package is automatically imported in every Java program?",
            new String[]{"java.util", "java.io", "java.lang", "java.net"},
            'C'
        ));

        System.out.println("[INFO] " + questions.size() + " default questions loaded.");
    }

    // Return the question list
    public ArrayList<Question> getQuestions() {
        return questions;
    }

   

    // Get total question count
    public int getSize() {
        return questions.size();
    }
}
