import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizApp {

    public static void showScore() {
        System.out.println("\n--- Previous Scores ---");

        try {
            File file = new File("score.txt");                                // Open score file
            Scanner reader = new Scanner(file);                                        // Read file content

            while (reader.hasNextLine()) {                                             // Loop through each line in file
                System.out.println(reader.nextLine());                                 // Print each saved score
            }

            reader.close();
        } catch (Exception e) {
            System.out.println("No Previous scores found.");                           // Runs if file doesn't exist
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);                                           // Scanner is used to take input from the user

        // ===================== MENU =====================
        System.out.println("===== QUIZ APP =====");
        System.out.println("1. Start Quiz");
        System.out.println("2. View Scores");
        System.out.print("Choose option: ");

        int choice = sc.nextInt();                                                     // Reads menu choice
        sc.nextLine();

        if (choice == 2) {
            showScore();                                                               // Display score
            return;                                                                    // Exit program
        }

        // ===================== Questions Database =====================
        Question[] questions = {                                                       // Array of Question objects (quiz database)

                // ================= EASY =================
                new Question("What does CPU stand for?",
                        new String[]{
                                "a) Central Process Unit",
                                "b) Central Processing Unit",
                                "c) Computer Personal Unit",
                                "d) Control Processing Unit"
                },
                        "b",
                        "easy"
                ),
                new Question(
                        "What is Java?",
                        new String[]{
                                "a) Operating System",
                                "b) Programming Language",
                                "c) Database",
                                "d) Browser"
                        },
                        "b",
                        "easy"
                ),
                new Question("Which symbol is used for comments in Java?",
                        new String[]{
                                "a) //",
                                "b) <!-- -->",
                                "c) **",
                                "d) ##"
                        },
                        "a",
                        "easy"
                ),

                new Question("Which keyword is used to create an object?",
                        new String[]{
                                "a) class",
                                "b) new",
                                "c) object",
                                "d) create"
                        },
                        "b",
                        "easy"
                ),

                new Question("Which data type stores true/false?",
                        new String[]{
                                "a) int",
                                "b) String",
                                "c) boolean",
                                "d) char"
                        },
                        "c",
                        "easy"
                ),

                // ================= MEDIUM =================
                new Question(
                        "Which keyword is used to create a class in Java?",
                        new String[]{
                                "a) function",
                                "b) define",
                                "c) class",
                                "d) new"
                        },
                        "c",
                        "medium"
                ),
                new Question(
                        "Which data type is used to store text in Java?",
                        new String[]{
                                "a) int",
                                "b) char",
                                "c) String",
                                "d) boolean"
                        },
                        "c",
                        "medium"
                ),
                new Question(
                        "What is the default value of an int in Java?",
                        new String[]{
                                "a) 0",
                                "b) null",
                                "c) 1",
                                "d) undefined"
                        },
                        "a",
                        "medium"
                ),
                new Question(
                        "Which method is the entry point of a Java program?",
                        new String[]{
                                "a) start()",
                                "b) run()",
                                "c) main()",
                                "d) init()"
                        },
                        "c",
                        "medium"
                ),
                new Question("Which loop runs at least once?",
                        new String[]{
                                "a) for loop",
                                "b) while loop",
                                "c) do-while loop",
                                "d) for-each loop"
                        },
                        "c",
                        "medium"
                ),

                // ================= HARD =================
                new Question(
                        "Which principle allows same method name with different parameters?",
                        new String[]{
                                "a) Inheritance",
                                "b) Encapsulation",
                                "c) Polymorphism",
                                "d) Abstraction"
                        },
                        "c",
                        "hard"
                ),
                new Question(
                        "Which collection does NOT allow duplicate elements?",
                        new String[]{
                                "a) List",
                                "b) ArrayList",
                                "c) Set",
                                "d) Vector"
                        },
                        "c",
                        "hard"
                ),
                new Question("What is used to handle exceptions in Java?",
                        new String[]{
                                "a) try-catch",
                                "b) if-else",
                                "c) switch",
                                "d) loop"
                        },
                        "a",
                        "hard"
                ),

                new Question("Which keyword is used for inheritance?",
                        new String[]{
                                "a) this",
                                "b) super",
                                "c) extends",
                                "d) implement"
                        },
                        "c",
                        "hard"
                ),

                new Question("Which interface is used for dynamic arrays?",
                        new String[]{
                                "a) Set",
                                "b) List",
                                "c) Map",
                                "d) Queue"
                        },
                        "b",
                        "hard"
                )
        };
        // ===================== User Input ==========================
        System.out.print("Enter your name: ");                                       // Ask user for their name
        String name = sc.nextLine();

        System.out.print("Choose difficulty (easy / medium / hard): ");              // Taking difficulty level from user
        String level = sc.nextLine().toLowerCase().trim();

        // ===================== Filter Questions =====================
        List<Question> filtered = new ArrayList<>();                                 // List to store only questions matching selected difficulty

        for(Question q : questions) {                                                // Loop through all questions and filter by difficulty
            if(q.difficulty.equalsIgnoreCase(level)) {
                filtered.add(q);                                                     // Add matching question
            }
        }
        if(filtered.isEmpty()){                                                      // If no questions match the selected difficulty
            System.out.println("No questions found for this difficulty.");
            return;
        }

        // ===================== Randomize Questions ====================
        Collections.shuffle(filtered);                                               // Randomly rearranges elements in a list.

        // ===================== Quiz Logic =============================
        int correctAnswers = 0;                                                      // Stores number of correct answers
        for(Question q : filtered) {                                                 // Loop through filtered questions only in the array
            System.out.println("\n" + q.question);                                   // Display question

            for(String option : q.options ) {                                        // Loop through answer options
                System.out.println(option);
            }

            String answer;                                                           // Stores user's answer
            // keep asking until user gives valid input
            while(true) {
                System.out.println("Your answer (a/b/c/d): ");
                answer = sc.nextLine().toLowerCase();

                if(answer.matches("[a-d]")) break;                             // Valid input -> exits Loop
                System.out.println("Invalid input. Try again.");
            }

            if(answer.equals(q.correctAnswer)) {
                System.out.println("Correct!");
                correctAnswers++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.correctAnswer);
            }
        }

        // ===================== Score Calculation =======================
        double score = correctAnswers * 100.0 / filtered.size();                    // Calculate final score as percentage

        System.out.print("\n===== Result ====== ");
        System.out.println();
        System.out.print("Player: " + name);
        System.out.print("Score: " + correctAnswers +"/" + filtered.size());
        System.out.println("Percentage: " + score + "%");
        System.out.println();

        // ===================== Save Score ==============================
        ScoreSaver.saveScore(name, score);                                          // Calls ScoreSaver class to save the user's name and score into a file (scores.txt)

        sc.close();
    }
}
