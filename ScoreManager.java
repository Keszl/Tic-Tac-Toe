package tictactoe;

import java.io.FileWriter;
import java.io.IOException;

public class ScoreManager {

    public static void saveScore(String winner) {
        try (FileWriter fw = new FileWriter("score.txt", true)) {
            fw.write(winner + " menang\n");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan skor");
        }
    }
}
