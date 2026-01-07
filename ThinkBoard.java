import java.util.ArrayList;
import java.util.Arrays;

public class ThinkBoard {

    // Stores board
    private static int[][] board;

    // Updates board after each new screen
    public static void updateBoard(int[][] board) {
        ThinkBoard.board = Arrays.copyOf(board, board.length);
    }

    // Return board
    public static int[][] getBoard() {
        return board;
    }


    // Returns coordinates of cells that are of v value near a cell
    private static ArrayList<int[]> countAdj(int[][] board, int x, int y, int v) {
        ArrayList<int[]> cells = new ArrayList<>(8);
        for (int x1 = -1; x1 <= 1; x1++) {
            for (int y1 = -1; y1 <= 1; y1++) {
                if (x + x1 >= 0 && x + x1 < board[0].length && y + y1 >= 0 && y + y1 < board.length && // Check if cell is in bounds
                    board[y + y1][x + x1] == v) { // Check if cell is unknown
                        cells.add(new int[]{x + x1, y + y1});
                }
            }
        }
        return cells;
    }

    // Places mines if number of adjacent cells is equal to mines near cells
    public static void placeMines() {
        int count = 0;
        for (int x = 0; x < board[0].length; x++) {
            for (int y = 0; y < board.length; y++) {
                if (board[y][x] > 0 && countAdj(board, x, y, -1).size() + countAdj(board, x, y, -2).size() == board[y][x]) {
                    for (int[] cords : countAdj(board, x, y, -1)) {
                        board[cords[1]][cords[0]] = -2;
                        count++;
                    }
                }
            }
        }
        // if (count == 0) {
        //     bruteForceMines();
        // }
    }

    // // Brute force solve - only called if normal solve does not work
    // public static void bruteForceMines() {

    // }

    // public static ArrayList<ArrayList<Boolean>> combinations(int n, int k) {
    //     ArrayList<ArrayList<Boolean>> solution = new ArrayList<>();
    //     if (n == k) {
    //         ArrayList<Boolean> sol = new ArrayList<>();
    //         for (int i = 0; i < k; i++) {
    //             sol.add(true);
    //         }
    //         solution.add(sol);
    //     }
    //     else {
    //         ArrayList<ArrayList<Boolean>> bombs = combinations(n - 1, k - 1);
    //         ArrayList<ArrayList<Boolean>> notBombs = combinations(n - 1, k);
    //         for (int i = 0; i < bombs.size(); i++) {
    //             // add a true to the front of bomb;
    //         }

    //         for (int i = 0; i < notBombs.size(); i++) {
    //             // add a false to the front of the bomb;
    //         }
    //     }
    //     return solution;
    // }

    // Check if board is valid
    public static boolean checkBoard(int[][] board) {
        for(int x = 0; x < board[0].length; x++) {
            for (int y = 0; y < board.length; y++) {
                if (board[y][x] != -1 && board[y][x] != -2 && countAdj(board, x, y, -2).size() > board[y][x]) {
                    return false;
                }
            }
        }
        return true;
    }

    // Reduces cells with mines next to them
    public static void updateCells() {
        for (int x = 0; x < board[0].length; x++) {
            for (int y = 0; y < board.length; y++) {
                if (board[y][x] > 0) {
                    board[y][x] -= countAdj(board, x, y, -2).size();
                }
            }
        }    
    }

    // Chooses the cells that are safe to clear
    public static ArrayList<int[]> safeCells() {
        ArrayList<int[]> safe = new ArrayList<>();
        int count = 0;

        for (int x = 0; x < board[0].length; x++) {
            for (int y = 0; y < board.length; y++) {
                if (board[y][x] == -1 && !countAdj(board, x, y, 0).isEmpty()) {
                    safe.add(new int[]{x, y});
                    count++;
                }
                else if (board[y][x] >= 0) {
                    count++;
                }
            }
        }

        Main.setUncoveredCells(count);
        return safe;
    }

}