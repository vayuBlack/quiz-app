import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);                                           // Scanner is used to take input from the user

        // ===================== Questions Database =====================
        Question[] questions = {                                                       // Array of Question objects (quiz database)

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
                )
        };
        // ===================== User Input ==========================
        System.out.print("Enter your name: ");                                       // Ask user for their name
        String name = sc.nextLine();

        System.out.print("Choose difficulty (easy / medium / hard): ");              // Taking difficulty level from user
        String level = sc.nextLine();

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

            System.out.print("Your answer: ");                                       // Get user's answer
            String answer = sc.nextLine();

            if(answer.equalsIgnoreCase(q.correctAnswer)) {                           // Check if answer is correct (ignores capital letters)
                System.out.println("Correct!");
                correctAnswers++;                                                    // increase score
            } else {
                System.out.println("Wrong!");
            }
        }

        // ===================== Score Calculation =======================
        double score = correctAnswers * 100.0 / filtered.size();                    // Calculate final score as percentage

        System.out.print("\n=============== ");
        System.out.print("Score: " + score + "% ");
        System.out.print(" Correct: " + correctAnswers +"/" + filtered.size());
        System.out.println(" =================");

        // ===================== Save Score ==============================
        ScoreSaver.saveScore(name, score);                                          // Calls ScoreSaver class to save the user's name and score into a file (scores.txt)
    }
}
