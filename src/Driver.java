import javax.swing.JOptionPane;

public class Driver {
    public static void main(String[] args)
    {
        System.out.println("Welcome to Jumble!!!");

        String word = JOptionPane.showInputDialog(null, "Enter A Word!");
        //JOptionPane.showMessageDialog(null, "Your word is " + word);

        Jumble j = new Jumble(word);
        //String jumbledWord = j.jumbler();

        String guess = JOptionPane.showInputDialog(null, "Your jumbled word is " + j.getJumbledWord() + "! Make a guess");

        while(j.getNumGuesses() < 3)
        {
            if(j.makeAGuess(guess))
            {
                JOptionPane.showMessageDialog(null, "Congratulations! You guessed correctly. The word was " + word);
                break;
            }
            else if(j.getNumGuesses() == 3)
            {
                JOptionPane.showMessageDialog(null, "Better luck next time! You're out of guesses. The word was " + word + ".");
            }
            else
            {
                guess = JOptionPane.showInputDialog(null, "Oops.. that's incorrect. Try again! Your jumbled word is " + j.getJumbledWord() + "!");
            }
        }
    }
}
