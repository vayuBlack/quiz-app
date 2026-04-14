import java.io.FileWriter;
import java.io.IOException;

public class ScoreSaver {
    public static void saveScore(String name, double score){                                    // This class is responsible for saving the user's score into a file

        try{
            FileWriter writer = new FileWriter("score.txt", true);              // FileWriter is used to write data into a file
                                                                                                // "true" means append mode (it will NOT overwrite old scores)
            writer.write(name + ":" + score + "\n");                                        // Writing the user's name and score into the file

            writer.close();                                                                     // Closing the file to save changes properly
        } catch (IOException e) {
            System.out.println("Error saving score!");                                          // This runs if there is an error while writing to the file
        }
    }
}
