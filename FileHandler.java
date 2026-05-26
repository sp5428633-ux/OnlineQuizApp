// FileHandler.java - Handles all file operations for questions

import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "questions.txt";

    // Save all questions to file
    public static void saveQuestions(ArrayList<Question> questions) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Question q : questions) {
                writer.write(q.toFileString());
                writer.newLine();
            }
            System.out.println("[INFO] Questions saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save questions: " + e.getMessage());
        }
    }

    // Load questions from file into ArrayList
    public static ArrayList<Question> loadQuestions() {
        ArrayList<Question> questions = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("[INFO] No question file found. Loading default questions.");
            return questions; // return empty list, defaults will be used
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) continue; // skip blank lines
                try {
                    Question q = Question.fromFileString(line);
                    questions.add(q);
                } catch (IllegalArgumentException e) {
                    System.out.println("[WARNING] Skipping invalid question at line " + lineNumber + ": " + e.getMessage());
                }
            }
            System.out.println("[INFO] Loaded " + questions.size() + " questions from " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("[ERROR] Could not read questions file: " + e.getMessage());
        }

        return questions;
    }

    // Check if question file exists
    public static boolean questionFileExists() {
        return new File(FILE_NAME).exists();
    }
}
