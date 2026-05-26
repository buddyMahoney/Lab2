import javax.swing.JOptionPane;

public class Driver {
    public static void main(String[] args)
    {
        System.out.println("Welcome to Jumble!!!");

        String word = JOptionPane.showInputDialog(null, "Enter A Word!");
        //JOptionPane.showMessageDialog(null, "Your word is " + word);

        Jumble j = new Jumble(word);
        //String jumbledWord = j.jumbler();

        String guess = JOptionPane.showInputDialog(null, "Your jumbled word is " + j.jumbledWord + "! Make a guess");

        if(guess.equalsIgnoreCase(word))
        {
            JOptionPane.showMessageDialog(null, "Congratulations! You guessed correctly. The word was " + word);
        }else
        {
            while (!guess.equalsIgnoreCase(word)) {
                j.numGuesses++;
                String attempt = JOptionPane.showInputDialog(null, "Oops.. that's incorrect. Try again! Your jumbled word is " + j.jumbledWord + "!");
                if(attempt.equalsIgnoreCase(word))
                {
                    JOptionPane.showMessageDialog(null, "Congratulations! You guessed correctly. The word was " + word + ".");
                    break;
                }else if(j.numGuesses > 1)
                {
                    JOptionPane.showMessageDialog(null, "Better luck next time! You're out of guesses. The word was " + word + ".");
                    break;
                }
            }
        }
    }
}
