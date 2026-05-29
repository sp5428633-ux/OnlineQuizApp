========================================
     ONLINE QUIZ APPLICATION
     
========================================

DESCRIPTION
-----------
A console-based Online Quiz Application built using Core Java.
Users can take MCQ-based quizzes, see their score, and review answers.
Questions are stored in and loaded from a text file.


PROJECT STRUCTURE
-----------------
OnlineQuizApp/
  ├── Main.java           --> Entry point, menu-driven interface
  ├── Question.java       --> OOP model for a single MCQ question
  ├── QuestionBank.java   --> Manages the list of questions
  ├── QuizEngine.java     --> Core quiz logic, scoring, review
  ├── FileHandler.java    --> File I/O for loading/saving questions
  └── questions.txt       --> Auto-generated question storage file


JAVA CONCEPTS USED
------------------
✔ OOP           : Classes, Objects, Constructors, Encapsulation, Methods
✔ Collections   : ArrayList<Question> to store questions dynamically
✔ File Handling : BufferedReader/BufferedWriter to read/write questions.txt
✔ Exception     : NumberFormatException, IOException, IllegalArgumentException
✔ Arrays        : String[] for MCQ options, char[] for user answers
✔ Menu-Driven   : Switch-case menu loop in Main.java


HOW TO COMPILE AND RUN
-----------------------
Step 1 - Open terminal / command prompt
Step 2 - Navigate to project folder:
         cd OnlineQuizApp

Step 3 - Compile all Java files:
         javac *.java

Step 4 - Run the application:
         java Main


MENU OPTIONS
------------
1. Start Quiz         --> Takes you through all MCQ questions
2. Show Last Result   --> Displays score and grade from last quiz
3. Answer Review      --> Shows which answers were correct/wrong
4. Instructions       --> How to use the app + grading table
5. Exit               --> Exits the application


GRADING SYSTEM
--------------
A+  = 100%          Outstanding - Perfect Score!
A   = 80% to 99%    Excellent
B   = 60% to 79%    Good
C   = 40% to 59%    Average
F   = Below 40%     Failed - Please review


QUESTION FILE FORMAT (questions.txt)
--------------------------------------
Each line = one question in this format:
  Question Text|Option A|Option B|Option C|Option D|CorrectLetter

Example:
  What is 2+2?|1|2|3|4|D

- The file is created automatically on first run
- Default 10 Java questions are loaded if file is missing
- You can manually add more questions to questions.txt


SAMPLE OUTPUT
-------------
========================================
      ONLINE QUIZ APPLICATION
      
========================================

-------- MAIN MENU --------
1. Start Quiz
2. Show Last Result
3. Answer Review (Correct/Wrong)
4. Instructions
5. Exit
Enter your choice (1-6): 1

Are you ready to start the quiz? (yes/no): yes

========================================
         QUIZ STARTED - GOOD LUCK!
========================================
Total Questions : 10
Each correct answer = 1 mark
No negative marking
Enter A, B, C, or D for each answer.
----------------------------------------

Q1. Which keyword is used to define a class in Java?
   A) define
   B) class
   C) object
   D) struct
   Your Answer: B
   --> Correct!

...

========================================
              FINAL RESULT
========================================
Total Questions  : 10
Correct Answers  : 8
Wrong Answers    : 2
Percentage       : 80.00%
----------------------------------------
Grade: A  | EXCELLENT! Great job!
========================================


FILES EXPLAINED
---------------
Main.java
  - Contains main() method
  - Runs a while loop showing the menu
  - Calls other classes based on user choice

Question.java
  - Model class with: questionText, options[], correctAnswer
  - Methods: display(), isCorrect(), toFileString(), fromFileString()

QuestionBank.java
  - Holds ArrayList<Question>
  - Loads questions from file or uses defaults
  - Has displayAllQuestions() for viewing

QuizEngine.java
  - Runs the quiz loop question by question
  - Validates input (only A/B/C/D accepted)
  - Calculates score and grade
  - Shows answer review

FileHandler.java
  - saveQuestions() writes ArrayList to questions.txt
  - loadQuestions() reads questions.txt into ArrayList
  - Handles missing file and bad lines gracefully

Feedback:
     Good job on the project. The implementation is well done, and the code structure is clean and easy to understand.
