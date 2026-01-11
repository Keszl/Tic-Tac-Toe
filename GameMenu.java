package tictactoe;

import java.util.Scanner;

public class GameMenu {

    public static int showMenu(Scanner sc) {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Main Game");
        System.out.println("2. Lihat Statistik");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");

        try {
            return sc.nextInt();
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }
}
