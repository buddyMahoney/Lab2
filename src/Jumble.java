import java.util.Random;

public class Jumble
{
    private String word;
    private String jumbledWord;
    private int numGuesses = 0;

    public Jumble(String w)
    {
        this.setWord(w);
        jumbler();
    }

    private String jumbler()
    {
        setJumbledWord(getWord());
        char[] letters = getJumbledWord().toCharArray();
        Random rand = new Random();

        for(int i = 0; i < getJumbledWord().length(); i++)
        {
            int randNumber = rand.nextInt(i + 1);
            char temp = letters[i];

            letters[i] = letters[randNumber];
            letters[randNumber] = temp;

        }
        setJumbledWord(new String(letters));

        return getJumbledWord();
    }

    public boolean makeAGuess(String guess)
    {
        boolean retVal = false;
        setNumGuesses(getNumGuesses() + 1);
        if(getWord().equalsIgnoreCase(guess))
        {
            retVal = true;
        }

        return retVal;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String w) {
        word = w;
    }

    public String getJumbledWord() {
        return jumbledWord.toLowerCase();
    }

    public void setJumbledWord(String jw) {
        jumbledWord = jw;
    }

    public int getNumGuesses() {
        return numGuesses;
    }

    public void setNumGuesses(int ng) {
        numGuesses = ng;
    }

}
