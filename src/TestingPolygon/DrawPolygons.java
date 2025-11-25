package TestingPolygon;

import javax.swing.*;

public class DrawPolygons {
    public static void main(String[] args) {
    JFrame frame = new JFrame("DrawPolygons");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    polygonsJPanel pjp = new polygonsJPanel();
    frame.add(pjp);
    frame.setSize(400,400);
    frame.setVisible(true);
    }
}
