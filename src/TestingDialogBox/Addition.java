package TestingDialogBox;
import javax.swing.JOptionPane;

public class Addition {
    public static void main(String[] args) {
        String firstNum = JOptionPane.showInputDialog("Enter first int ");
        String secondNum = JOptionPane.showInputDialog("Enter second int ");
        int num1 = Integer.parseInt(firstNum);
        int num2 = Integer.parseInt(secondNum);
        int sum = num1 + num2;
        JOptionPane.showMessageDialog(null, "The sum is "+sum, "Sum of two integers", JOptionPane.PLAIN_MESSAGE);
    }
}
