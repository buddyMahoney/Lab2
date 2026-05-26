import java.util.Random;

public class Jumble
{
    String word;
    String jumbledWord;
    int numGuesses = 0;

    public Jumble(String w)
    {
        this.word = w;
        jumbler();
    }

    private String jumbler()
    {
        jumbledWord = word;
        char[] letters = jumbledWord.toCharArray();
        Random rand = new Random();

        for(int i = 0; i < jumbledWord.length(); i++)
        {
            int randNumber = rand.nextInt(i + 1);
            char temp = letters[i];

            letters[i] = letters[randNumber];
            letters[randNumber] = temp;

        }
        jumbledWord = new String(letters);
        return jumbledWord;
    }


}
