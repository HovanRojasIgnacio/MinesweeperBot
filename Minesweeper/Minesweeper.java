import java.util.Scanner;

public class Minesweeper {

    public static void main(String[] args) {
        // Initialize the game board and start the game
        GameBoard gameBoard = new GameBoard(10, 10, 60); 
        gameBoard.startGame();
        gameBoard.printBoard();
        int x = -1, y = -1; // Initialize x and y to avoid compilation error
        Scanner scanner = new Scanner(System.in);
        while (!gameBoard.hasWon()) {
            System.out.println("Enter what you want to do: ");
            System.out.println("1. Reveal a cell");
            System.out.println("2. Flag a cell");
            int choice = scanner.nextInt();
            if (choice == 1) {
                System.out.println("Enter the coordinates to reveal (x y): ");
                x = scanner.nextInt();
                y = scanner.nextInt();
                gameBoard.revealCell(x, y);
            } else if (choice == 2) {
                System.out.println("Enter the coordinates to flag (x y): ");
                x = scanner.nextInt();
                y = scanner.nextInt();
                gameBoard.flagCell(x, y);
            }else {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }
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