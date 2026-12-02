import java.io.FileWriter;
import java.io.IOException;

public class ScoreManager {

    public void saveScore(int score) {

        try {

            FileWriter fw = new FileWriter(
                "scores.txt", true
            );

            fw.write("Score: " + score + "\n");

            fw.close();

            System.out.println("Score saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving score!");
        }
    }
}