package TestingBorderLayout;

import javax.swing.JFrame;

public class BorderLayoutTest extends JFrame {
    public static void main(String[] args) {
        BorderLayoutFrame frame = new BorderLayoutFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setSize(400,400);
    }
}
