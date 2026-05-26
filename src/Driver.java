import javax.swing.JOptionPane;

public class Driver {
    public static void main(String[] args)
    {
        System.out.println("Welcome to Jumble!!!");

        String word = JOptionPane.showInputDialog(null, "Enter A Word!");
        //JOptionPane.showMessageDialog(null, "Your word is " + word);

        Jumble j = new Jumble(word);
        //String jumbledWord = j.jumbler();

        JOptionPane.showMessageDialog(null, "Your jumbled word is " + j.jumbledWord);

    }
}
