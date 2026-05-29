import javax.swing.JOptionPane;

public class Driver {
    public static void main(String[] args)
    {
        System.out.println("Welcome to Jumble!!!");

        //prompts the user for a word and a hint
        String word = JOptionPane.showInputDialog(null, "Enter A Word!");
        String hint = JOptionPane.showInputDialog(null, "Enter a hint!");

        //Creates a new jumble game
        Jumble j = new Jumble(word, hint);

        while(j.hintCheck(hint, word))
        {  //checks to make sure the word is not in the hint
            hint = JOptionPane.showInputDialog(null, "Oops! You're hint contained the word. Enter another hint!");
        }

        //The three options that will be in the menu
        String[] options = {"Make a guess", "Receive a hint", "Move a letter to the correct position"};
        int choice;

        //as long as the user has not guessed incorrectly 3 times
        while(j.getNumGuesses() < 3)
        {
            //prompt the user with the menu
            choice = JOptionPane.showOptionDialog(null, "Your jumbled word is " + j.getJumbledWord(), "Welcome to Jumble!", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

            if(choice == 0)
            { //if they want to guess
                //prompt the user to make a guess
                String guess = JOptionPane.showInputDialog(null, "Your jumbled word is " + j.getJumbledWord() + "! Make a guess");

                if(j.makeAGuess(guess))
                { // if the guess is correct
                    JOptionPane.showMessageDialog(null, "Congratulations! You guessed correctly. The word was " + word);
                    break;
                }
                else if(j.getNumGuesses() == 3)
                { // if the guess is incorrect and the user is out of tries
                    JOptionPane.showMessageDialog(null, "Better luck next time! You're out of guesses. The word was " + word + ".");
                }
                else
                { // if the guess is incorrect and the user still has tries
                    JOptionPane.showMessageDialog(null, "Oops.. that's incorrect. Try again!");
                }

            }else if(choice == 1)
            {// if they want a hint
                JOptionPane.showMessageDialog(null, "You're hint is: " + hint);

            }else if(choice == 2)
            {// If they want to move a letter to the correct position
                    j.moveALetter();
                    JOptionPane.showMessageDialog(null, "You're new jumbled word is " + j.getJumbledWord());
            }
        }
    }
}
