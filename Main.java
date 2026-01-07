import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Main {
    public static int uncovered_cells = 0;
    public final static int TOTAL_UNCOVERED_CELLS = 18*14 - 40;

    public static void main(String[] args) throws IOException, AWTException, InterruptedException {

        // Clear cache every run
        File index = new File("C:\\Users\\david\\Documents\\Java\\Minesweeper Bot\\images");
        File currentFile;
        String[] entries = index.list();
        for (String s : entries) {
            currentFile = new File(index.getPath(), s);
            currentFile.delete();
        }

        // Allow time to alt-tab
        Thread.sleep(1500);
        
        while (uncovered_cells != TOTAL_UNCOVERED_CELLS) {
            // Input screen into ThinkBoard
            ThinkBoard.updateBoard(ReadScreen.readBoard());

            // Update mines and cells
            ThinkBoard.placeMines();
            ThinkBoard.updateCells();

            // // Debug
            // System.out.println();
            // for (int[] row : ThinkBoard.getBoard()) {
            //     for (int cell : row) {
            //         System.out.print("" + cell + "\t");
            //     }
            //     System.out.println();
            // }

            // Click safe squares
            Clicker.clickSafe(ThinkBoard.safeCells(), ReadScreen.getX(), ReadScreen.getY(), ReadScreen.getSize());

            // Give time for clicked squares to animate
            Thread.sleep(700);
        }
    }

    public static void setUncoveredCells(int x) {
        uncovered_cells = x;
    }
}