import java.util.Random;

public class Jumble
{
    private String word;
    private String jumbledWord;
    private int numGuesses = 0;
    private String hint;

    public Jumble(String w, String h)
    {
        this.setWord(w);
        this.setHint(h);

        jumbler();
    }

    private String jumbler()
    {
        setJumbledWord(getWord()); // set the jumbled word to the correct word
        char[] letters = getJumbledWord().toCharArray(); // turn in into an array of chars
        Random rand = new Random();

        for (int i = 0; i < getJumbledWord().length(); i++)
        {
            int randNumber = rand.nextInt(i + 1);
            char temp = letters[i];

            letters[i] = letters[randNumber]; // swap the correct letter with another
            letters[randNumber] = temp;

        }
        setJumbledWord(new String(letters));

        return getJumbledWord();
    }

    public boolean makeAGuess(String guess)
    {
        boolean retVal = false;
        setNumGuesses(getNumGuesses() + 1);
        if (getWord().equalsIgnoreCase(guess)) // if the guess == the word
        {
            retVal = true; // return true
        }

        return retVal;
    }

    public boolean hintCheck(String h, String w)
    {
        boolean retVal = false;

        if (h.toLowerCase().contains(w.toLowerCase())) // if the hint contains the word
        {
            retVal = true; // return true
        }

        return retVal;
    }

    public void moveALetter()
    {
        // turns the jumbledWord and word to char arrays
        char[] letters = getJumbledWord().toCharArray();
        char[] correctLetters = getWord().toCharArray();
        char temp;
        boolean movedLetters = false;

        for (int i = 0; i < letters.length && !movedLetters; i++)
        { // loop if i < the length of letters AND we have not yet moved a letter
            if (letters[i] != correctLetters[i])
            { // if the letter at pos i is not in the correct spot
                for (int j = 0; j < correctLetters.length; j++)
                { //loop through the correct letters
                    if (correctLetters[j] == letters[i])
                    { // if the correct letter is equal to letters at pos i
                        //swap the letters with each other
                        temp = letters[i];
                        letters[i] = letters[j];
                        letters[j] = temp;
                        movedLetters = true; // mark that we have swapped one letter
                        break;
                    }
                }
            }
        }

        String newJumbledWord = new String(letters);
        setJumbledWord(newJumbledWord); // set the new jumbled word
    }

    // getters and setters for private data members
    public String getWord()
    {
        return word;
    }

    public void setWord(String w)
    {
        word = w;
    }

    public String getJumbledWord()
    {
        return jumbledWord.toLowerCase();
    }

    public void setJumbledWord(String jw)
    {
        jumbledWord = jw;
    }

    public int getNumGuesses()
    {
        return numGuesses;
    }

    public void setNumGuesses(int ng)
    {
        numGuesses = ng;
    }

    public String getHint()
    {
        return hint;
    }

    public void setHint(String h)
    {
        this.hint = h;
    }
}
