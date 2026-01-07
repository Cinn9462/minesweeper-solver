import java.awt.*;
import java.awt.event.InputEvent;
import java.util.ArrayList;

public class Clicker {

    // Robot
    private static Robot robot;
    static {
        try {
            robot = new Robot();
        } catch (AWTException e) {
            System.out.println("AWTEXception occured in Clicker class");
        }
    }

    public static void clickSafe(ArrayList<int[]> safeCells, int x, int y, int cell_size) throws InterruptedException {
        for (int[] cell : safeCells) {
            robot.mouseMove(x + cell[0] * cell_size + cell_size / 2, y + cell[1] * cell_size + cell_size / 2);
            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        }

        robot.mouseMove(0, 0);
    }
}