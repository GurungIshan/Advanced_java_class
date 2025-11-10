package TestingFrame;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class SimpleFrameTest {
    public static void main(String[] args) {

        SimpleFrame frame = new SimpleFrame();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//    JFrame frame = new JFrame("Simple Frame");
//    JLabel label = new JLabel("Hello World", JLabel.CENTER);
//    frame.add(label);
//    frame.setSize(400,200);
//    frame.setVisible(true);
    }
}
