import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Board {
    public static final int SIZE = 10;
    private ArrayList<Ship> ships = new ArrayList<>();
    private char[][] board = new char[SIZE][SIZE];
    private Random rand = new Random();

    public Board() {
        // Initialize board
        for (int i = 0; i < SIZE; i++) Arrays.fill(board[i], 'B');
        placeShips();
    }

    private void placeShips() {
        int[] shipSizes = {5, 4, 3, 3, 2};
        for (int size : shipSizes) {
            boolean placed = false;
            while (!placed) {
                boolean horizontal = rand.nextBoolean();
                int row = rand.nextInt(SIZE);
                int col = rand.nextInt(SIZE);
                ArrayList<Point> tempCells = new ArrayList<>();

                boolean canPlace = true;
                for (int i = 0; i < size; i++) {
                    int r = row + (horizontal ? 0 : i);
                    int c = col + (horizontal ? i : 0);
                    if (r >= SIZE || c >= SIZE || board[r][c] == 'S') {
                        canPlace = false;
                        break;
                    }
                    tempCells.add(new Point(r, c));
                }

                if (canPlace) {
                    for (Point p : tempCells) board[p.x][p.y] = 'S';
                    ships.add(new Ship(tempCells));
                    placed = true;
                }
            }
        }
    }

    public char fireAt(int row, int col) {
        if (board[row][col] == 'S') {
            board[row][col] = 'H';
            for (Ship ship : ships) {
                if (ship.isHit(new Point(row, col))) {
                    return ship.isSunk() ? 'X' : 'H';
                }
            }
        } else if (board[row][col] == 'B') {
            board[row][col] = 'M';
            return 'M';
        }
        return board[row][col];
    }

    public boolean allShipsSunk() {
        for (Ship ship : ships) if (!ship.isSunk()) return false;
        return true;
    }
}
