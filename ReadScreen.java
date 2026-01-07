import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class ReadScreen {
    
    // Robot
    private static Robot robot;
    static {
        try {
            robot = new Robot();
        } catch (AWTException e) {
            // catch AWTException
        }
    }
    
    // Screenshot
    private static BufferedImage ss;
    private static int count = 0;

    // Board location and dimensions
    private final static int HORZ_CELLS = 18;
    private final static int VERT_CELLS = 14;

    private static int board_x;
    private static int board_y;
    private static int cell_size = 1;

    private final static Rectangle board_size;
    static {
        int width = Toolkit.getDefaultToolkit().getScreenSize().width;
        int height = Toolkit.getDefaultToolkit().getScreenSize().height;

        // Captures entire current screen
        ss = robot.createScreenCapture(new Rectangle(0, 0, width, height));
        
        // Finds start of header
        int header_x = 0;
        int header_y = 0;

        while (ss.getRGB(header_x, header_y) != -11897556) {
            header_x++;
            if (header_x == height) {
                header_x = 0;
                header_y++;
            }
        }

        board_x = header_x;
        board_y = header_y;

        // Finds start of board
        while (ss.getRGB(header_x, board_y) == -11897556) {
            board_y++;
        }

        // Finds start of next square to determine cell size
        while (ss.getRGB(board_x + cell_size, board_y) == ss.getRGB(board_x + cell_size -1, board_y)) {
            cell_size++;
        }

        // Create screen size
        board_size = new Rectangle(board_x, board_y, cell_size * HORZ_CELLS, cell_size * VERT_CELLS);
    }

    // Takes screenshot of board
    public static void takeImage() throws IOException {
        ss = robot.createScreenCapture(board_size);
        count++;
        ImageIO.write(ss, "png", new File("C:\\Users\\david\\Documents\\Java\\Minesweeper Bot\\images\\screen " + count + ".png"));
        if (count > 50) {
            System.exit(0);
        }
    }

    // Color array: Green, Tan, 1, 2, 3, 4, 5, 6, 7, 8
    private final static int[][] colors = {
        {170, 215, 81},
        {215, 184, 153},
        {25, 118, 210},
        {56, 142, 60},
        {211, 47, 47},
        {123, 31, 162},
        {249, 149, 23},
        {0, 151, 167},
        {66, 66, 66},
        {158, 158, 158}   
    };
    
    // Returns the int of the cell corresponding to the coordinates
    // -1 for unkown, 0-8 for bombs near
    public static int cellReader(int x, int y) {
        int cell = -1;

        for (int cell_x = 0; cell_x < cell_size; cell_x++) {
            for (int cell_y = 0; cell_y < cell_size; cell_y++) {
                
                Color rgb = new Color(ss.getRGB(x + cell_x, y + cell_y));
                int red = rgb.getRed();
                int green = rgb.getGreen();
                int blue = rgb.getBlue();

                for (int i = colors.length - 1; i >= 0; i--) {
                    if ((Math.abs(Color.RGBtoHSB(red, green, blue, null)[0] - Color.RGBtoHSB(colors[i][0], colors[i][1], colors[i][2], null)[0]) < 0.07) &&
                        (Math.abs(Color.RGBtoHSB(red, green, blue, null)[1] - Color.RGBtoHSB(colors[i][0], colors[i][1], colors[i][2], null)[1]) < 0.07)) {
                        cell = Math.max(cell, i - 1);
                    }
                }

            }
        }
        return cell;
    }

    // Returns the board as a 2d array of integers
    public static int[][] readBoard() throws IOException {
        // Take an image
        takeImage();

        int[][] board = new int[VERT_CELLS][HORZ_CELLS];

        // Fill board with appropriate cells
        for (int x = 0; x < HORZ_CELLS; x++) {
            for (int y = 0; y < VERT_CELLS; y++) {
                board[y][x] = cellReader(x * cell_size, y * cell_size);
            }
        }
        
        return board;
    }

    public static int getX() {
        return board_x;
    }

    public static int getY() {
        return board_y;
    }

    public static int getSize() {
        return cell_size;
    }
}
