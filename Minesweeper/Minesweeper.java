import java.util.Scanner;

public class Minesweeper {

    public static void main(String[] args) {
        // Initialize the game board and start the game
        GameBoard gameBoard = new GameBoard(10, 10, 60); 
        gameBoard.startGame();
        gameBoard.printBoard();
        Scanner scanner = new Scanner(System.in);
        while (!gameBoard.hasWon()) {
            System.out.println("Enter the coordinates to reveal (x y): ");
            int x = scanner.nextInt();
            int y = scanner.nextInt();      
            gameBoard.revealCell(x, y);
            gameBoard.printBoard();
            if(gameBoard.hasLost(x, y)) {
                System.out.println("Game Over! You hit a mine.");
                scanner.close();
                return;
            }

        }
        scanner.close();
    }

}