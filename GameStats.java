package tictactoe;

public class GameStats {
    private static int totalGames = 0;
    private static int totalWins = 0;

    public static void addGame() {
        totalGames++;
    }

    public static void addWin() {
        totalWins++;
    }

    public static void showStats() {
        System.out.println("\n=== STATISTIK ===");
        System.out.println("Total Game : " + totalGames);
        System.out.println("Total Menang: " + totalWins);
    }
}
