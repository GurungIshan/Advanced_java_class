package Test;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class ButtonFrame extends JFrame {
    private JButton btn1;
    private JButton btn2;

    public ButtonFrame() {
        super("Button Frame");
        setLayout( new FlowLayout() );
        btn1 = new JButton("Plain Button");
        btn1.setBounds(50,50,100,50);
        add(btn1);

        Icon icon = new ImageIcon(getClass().getResource("bug1.png"));
        btn2 = new JButton("Fancy Button",icon);
        btn2.setBounds(100,50,100,50);
        add(btn2);

        ButtonHandler handler = new ButtonHandler();
        btn1.addActionListener(handler);
        btn2.addActionListener(handler);
    }

    public class  ButtonHandler implements ActionListener{

        public void actionPerformed(ActionEvent e) {
            String string ="";

            if(e.getSource() == btn1)
                string = String.format("Plain button",e.getActionCommand());
            else if (e.getSource()== btn2)
                string = String.format("Fancy button",e.getActionCommand());

            JOptionPane.showMessageDialog(null,string);
        }
    }
}
