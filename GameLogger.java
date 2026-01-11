package tictactoe;

import java.io.FileWriter;
import java.io.IOException;

public class GameLogger {

    public static void log(String message) {
        try (FileWriter fw = new FileWriter("game_log.txt", true)) {
            fw.write(message + "\n");
        } catch (IOException e) {
            System.out.println("Gagal menulis log");
        }
    }
}
