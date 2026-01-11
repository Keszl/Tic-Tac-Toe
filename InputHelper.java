package tictactoe;

import java.util.Scanner;

public class InputHelper {

    public static int getMove(Scanner sc) throws GameException {
        System.out.print("Masukkan posisi (1-9): ");
        try {
            int input = sc.nextInt();
            return input;
        } catch (Exception e) {
            sc.nextLine();
            throw new GameException("Input harus angka");
        }
    }
}
