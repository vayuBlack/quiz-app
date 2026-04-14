public class Question {
    String question;                                                           // Stores the question text
    String[] options;                                                          // Stores multiple answer options (a, b, c)
    String correctAnswer;                                                      // Stores the correct answer
    String difficulty;                                                         // Stores difficulty level (easy, medium, hard)

    // Constructor: used to create a Question object
    Question(String question, String[] options, String correctAnswer, String difficulty) {
        // 'this' refers to current object variables
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.difficulty = difficulty;
    }
}
