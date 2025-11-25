package DrawingColors;

import javax.swing.*;

public class ShowColor {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Show Color");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,400);
        ColorJPanel colorPanel = new ColorJPanel();
        frame.add(colorPanel);
        frame.setVisible(true);
    }
}
