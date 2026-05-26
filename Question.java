// Question.java - Model class representing a single MCQ question

public class Question {

    private String questionText;
    private String[] options;       
    private char correctAnswer;    

    // Constructor
    public Question(String questionText, String[] options, char correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = Character.toUpperCase(correctAnswer);
    }

    // Getters
    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public char getCorrectAnswer() {
        return correctAnswer;
    }

    // Check if user's answer is correct
    public boolean isCorrect(char userAnswer) {
        return Character.toUpperCase(userAnswer) == correctAnswer;
    }

    // Display the question with options
    public void display(int questionNumber) {
        System.out.println("\nQ" + questionNumber + ". " + questionText);
        char optionLabel = 'A';
        for (String option : options) {
            System.out.println("   " + optionLabel + ") " + option);
            optionLabel++;
        }
    }

    // Convert question to file-storable string format
    // Format: questionText|optA|optB|optC|optD|correctAnswer
    public String toFileString() {
        return questionText + "|" +
               options[0] + "|" +
               options[1] + "|" +
               options[2] + "|" +
               options[3] + "|" +
               correctAnswer;
    }

    // Create a Question object from a file line
    public static Question fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid question format: " + line);
        }
        String text = parts[0];
        String[] opts = { parts[1], parts[2], parts[3], parts[4] };
        char answer = parts[5].charAt(0);
        return new Question(text, opts, answer);
    }
}
