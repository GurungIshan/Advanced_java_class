package DrawingShapes;

import java.awt.Color;
import javax.swing.JFrame;

public class LinesRectsOval {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Drawing lines rectangles and ovals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        LinesRectsOvalsJPanel lines = new LinesRectsOvalsJPanel();
        lines.setBackground(Color.WHITE);
        frame.add(lines);
        frame.setSize(400,400);
        frame.setVisible(true);
    }
}
