//package TestingMouseEventHandling;
//
//import java.awt.Color;
//import java.awt.BorderLayout;
//import java.awt.event.MouseListener;
//import java.awt.event.MouseMotionListener;
//import java.awt.event.MouseEvent;
//import javax.swing.JFrame;
//import javax.swing.JLabel;
//import javax.swing.JPanel;
//
//public class MouseTrackerFrame extends JFrame {
//    private JPanel mousePanel;
//    private JLabel statusBar;
//
//    public MouseTrackerFrame(){
//        super("Demo Mouse Event");
//        mousePanel = new JPanel();
//        mousePanel.setBackground(Color.GRAY);
//        add(mousePanel, BorderLayout.CENTER);
//        statusBar = new JLabel("Mouse outside JPanel");
//        add(statusBar, BorderLayout.SOUTH);
//
//        MouseHandler handler = new MouseHandler();
//        mousePanel.addMouseListener(handler);
//        mousePanel.addMouseMotionListener(handler);
//    }
//    private class MouseHandler implements MouseListener, MouseMotionListener{
//        public void mouseClicked(MouseEvent event){
//            statusBar.setText(String.format("Clicked at [%d, %d]",event.getX(), event.getY()));
//        }
//        public void mousePressed(MouseEvent event){
//            statusBar.setText(String.format("Pressed at [%d, %d]",event.getX(), event.getY()));
//        }
//        public void mouseReleased(MouseEvent event){
//            statusBar.setText(String.format("Released at [%d, %d]", event.getX(), event.getY()));
//        }
//        public void mouseEntered(MouseEvent event){
//            statusBar.setText(String.format("Mouse entered at [%d, %d]", event.getX(), event.getY()));
//            mousePanel.setBackground(Color.green);
//        }
//        public void mouseExited(MouseEvent event){
//            statusBar.setText("Mouse exited JPanel");
//            mousePanel.setBackground(Color.white);
//        }
//        public void mouseDragged(MouseEvent event){
//            statusBar.setText(String.format("Dragged at [%d, %d]", event.getX(), event.getY()));
//        }
//        public void mouseMoved(MouseEvent event){
//            statusBar.setText(String.format("Moved at [%d, %d]", event.getX(), event.getY()));
//        }
//    }
//}


package TestingMouseEventHandling;

import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MouseTrackerFrame extends JFrame {
    private JPanel mousePanel;
    private JLabel statusBar;

    public MouseTrackerFrame(){
        super("Demo Mouse Event");
        mousePanel = new JPanel();
        mousePanel.setBackground(Color.GRAY);
        add(mousePanel, BorderLayout.CENTER);
        statusBar = new JLabel("Mouse outside JPanel");
        add(statusBar, BorderLayout.SOUTH);

        MouseHandler handler = new MouseHandler();
        mousePanel.addMouseListener(handler);
        mousePanel.addMouseMotionListener(handler);
    }
    private class MouseHandler extends MouseAdapter {
        public void mouseClicked(MouseEvent event){
            statusBar.setText(String.format("Clicked at [%d, %d]",event.getX(), event.getY()));
        }
        public void mousePressed(MouseEvent event){
            statusBar.setText(String.format("Pressed at [%d, %d]",event.getX(), event.getY()));
        }
//        public void mouseReleased(MouseEvent event){
//            statusBar.setText(String.format("Released at [%d, %d]", event.getX(), event.getY()));
//        }
//        public void mouseEntered(MouseEvent event){
//            statusBar.setText(String.format("Mouse entered at [%d, %d]", event.getX(), event.getY()));
//            mousePanel.setBackground(Color.green);
//        }
//        public void mouseExited(MouseEvent event){
//            statusBar.setText("Mouse exited JPanel");
//            mousePanel.setBackground(Color.white);
//        }
//        public void mouseDragged(MouseEvent event){
//            statusBar.setText(String.format("Dragged at [%d, %d]", event.getX(), event.getY()));
//        }
//        public void mouseMoved(MouseEvent event){
//            statusBar.setText(String.format("Moved at [%d, %d]", event.getX(), event.getY()));
//        }
    }
}

