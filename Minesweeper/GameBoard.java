import java.util.Random;

public class GameBoard {

    private int width;
    private int height;
    private int numMines;
    private boolean[][] mines; // 2D array to represent the mine locations
    private int[][] revealed; // 2D array to represent revealed cells
    private boolean[][] flagged; // 2D array to represent flagged cells
    private boolean firstMove; // Flag to indicate if the first move has been made

    public static final int MINE = -999; // Constant to represent a mine in the revealed array
    public static final int UNREVEALED = -1; // Constant to represent an unrevealed cell in the revealed array
    public static final int NO_MINE_NEARBY = 0; // Constant to represent a revealed cell in the revealed array

    public GameBoard(int width, int height, int numMines) {
        // Initialize the game board with the specified dimensions and number of mines
        this.width = width;
        this.height = height;
        this.numMines = numMines;
        this.mines = new boolean[height][width];
        this.revealed = new int[height][width];
        for(int i = 0; i < height; i++) {
            for(int j = 0; j < width; j++) {
                this.revealed[i][j] = UNREVEALED; // Initialize all cells as unrevealed
            }
        }
        this.flagged = new boolean[height][width];
        this.firstMove = true;
    }

    public void startGame() {
        System.out.println(
                "Starting Minesweeper game with board size: " + width + "x" + height + " and " + numMines + " mines.");
        placeMines();
        System.out.println(this.toString());
    }

    private void placeMines() {
        for (int i = 0; i < numMines; i++) {
            Random rand = new Random();
            int x, y;
            do {
                x = rand.nextInt(width);
                y = rand.nextInt(height);
            } while (mines[y][x]);
            mines[y][x] = true;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                sb.append(mines[y][x] ? "M " : ". ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getNumMines() {
        return numMines;
    }

    public boolean[][] getMines() {
        return mines.clone();
    }

    public void resetBoard() {
        this.mines = new boolean[height][width];
        this.revealed = new int[height][width];
        for(int i = 0; i < height; i++) {
            for(int j = 0; j < width; j++) {
                this.revealed[i][j] = UNREVEALED; // Initialize all cells as unrevealed
            }
        }
        this.flagged = new boolean[height][width];
        this.firstMove = true;
    }

    public void revealCell(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            System.out.println("Invalid cell coordinates.");
            return;
        }
        revealed[y][x] = NO_MINE_NEARBY;
        if (mines[y][x]) {
            if(firstMove) {
                // If it's the first move and the player hits a mine, reset the board and place mines again
                System.out.println("First move hit a mine! Resetting the board.");
                resetBoard();
                placeMines();
                revealCell(x, y); // Reveal the cell again after resetting
                
            } else {
                revealed[y][x] = MINE; // Mark the cell as revealed
                System.out.println("Boom! You hit a mine at (" + x + ", " + y + "). Game over.");
            }

        } else {
            System.out.println("Safe! No mine at (" + x + ", " + y + ").");
            revealed[y][x] = countAdjacentMines(x, y); // Count adjacent mines and update the revealed array
            revealAdjacentCells(x, y);
        }
        firstMove = false;
    }

    private int countAdjacentMines(int x, int y) {
        int count = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0)
                    continue; // Skip the current cell
                int newX = x + dx;
                int newY = y + dy;
                if (newX >= 0 && newX < width && newY >= 0 && newY < height && mines[newY][newX]) {
                    count++;
                }
            }
        }
        return count;
    }

    private void revealAdjacentCells(int x, int y) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0)
                    continue; 
                if (dx != 0 && dy != 0)
                    continue; 
                int newX = x + dx;
                int newY = y + dy;
                if (newX >= 0 && newX < width && newY >= 0 && newY < height && revealed[newY][newX] == UNREVEALED
                        && !mines[newY][newX]) {
                    revealCell(newX, newY);
                }
            }
        }
    }

    public void flagCell(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            System.out.println("Invalid cell coordinates.");
            return;
        }
        flagged[y][x] = !flagged[y][x]; // Toggle the flag state
        System.out.println("Cell at (" + x + ", " + y + ") has been " + (flagged[y][x] ? "flagged." : "unflagged."));
    }

    public boolean hasWon() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (!mines[y][x] && revealed[y][x] == UNREVEALED) {
                    return false; // There are still non-mine cells that haven't been revealed
                }
            }
        }
        return true; 
    }

    public void printBoard() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (revealed[y][x] == UNREVEALED) {
                    System.out.print("# ");
                } else if (revealed[y][x] == MINE) {
                    System.out.print("M ");
                } else {
                    System.out.print(revealed[y][x] + " ");
                }
            }
            System.out.println();
        }
    }

    public boolean hasLost(int x, int y) {
        return mines[y][x] && revealed[y][x] == MINE;
    }

}
