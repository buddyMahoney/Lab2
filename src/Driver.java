import javax.swing.JOptionPane;

public class Driver {
    public static void main(String[] args)
    {
        System.out.println("Welcome to Jumble!!!");

        String word = JOptionPane.showInputDialog(null, "Enter A Word!");
        JOptionPane.showMessageDialog(null, "Your name is " + word);
    }
}
