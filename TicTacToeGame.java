package tictactoe;

import java.util.Scanner;

public class TicTacToeGame extends Game {

    private Board board;
    private Player[] players;
    private int currentPlayerIndex;

    public TicTacToeGame() {
        players = new Player[2];
        players[0] = new HumanPlayer("Player 1", 'X');
        players[1] = new HumanPlayer("Player 2", 'O');
    }

    @Override
    public void start() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            choice = GameMenu.showMenu(sc);

            switch (choice) {
                case 1 -> playGame(sc);
                case 2 -> GameStats.showStats();
                case 0 -> System.out.println("Terima kasih telah bermain!");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 0);
    }

    private void playGame(Scanner sc) {
        board = new Board();
        currentPlayerIndex = 0;
        boolean gameOver = false;

        GameStats.addGame();
        GameLogger.log("Game baru dimulai");

        while (!gameOver) {
            board.display();
            Player currentPlayer = players[currentPlayerIndex];

            try {
                System.out.println(currentPlayer.getName() + " (" + currentPlayer.getSymbol() + ")");
                int position = InputHelper.getMove(sc);
                board.placeMove(position, currentPlayer.getSymbol());

                if (board.checkWin(currentPlayer.getSymbol())) {
                    board.display();
                    System.out.println(currentPlayer.getName() + " MENANG!");
                    ScoreManager.saveScore(currentPlayer.getName());
                    GameStats.addWin();
                    GameLogger.log(currentPlayer.getName() + " menang");
                    gameOver = true;
                } else if (board.isFull()) {
                    board.display();
                    System.out.println("HASIL SERI!");
                    GameLogger.log("Game seri");
                    gameOver = true;
                } else {
                    currentPlayerIndex = (currentPlayerIndex + 1) % 2;
                }

            } catch (GameException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
