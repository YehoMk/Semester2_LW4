import java.util.ArrayList;


/**
 * Клас слова, що є елементом речення
 */
public class Word implements SentenceElement{
    private Letter[] letters;

    /**
     * Конструктор слова на основі рядка
     *
     * @param wordString рядок
     */
    public Word(String wordString) {
        this.letters = new Letter[wordString.length()];
        for (int i = 0; i < wordString.length(); i++) {
            this.letters[i] = new Letter(wordString.charAt(i));
        }
    }

    /**
     * Конструктор на основі масиву літер
     *
     * @param letters масив об'єктів класу Letter
     */
    public Word(Letter[] letters) {
        this.letters = letters;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter letter : letters) {
            sb.append(letter.getLetter());
        }
        return sb.toString();
    }


    /**
     * Прибирає в слові всі наступні входження першої літери
     *
     */
    public void removeFirstLetterRepeats() {
        if (letters == null || letters.length <= 1) {
            return;
        }

        char firstLetter = letters[0].getLetter();
        char firstLetterLower = Character.toLowerCase(firstLetter);
        char firstLetterUpper = Character.toUpperCase(firstLetter);

        ArrayList<Letter> cleanedList = new ArrayList<>();
        cleanedList.add(letters[0]);
        for (Letter letter : letters) {
            if (letter.getLetter() != firstLetterLower && letter.getLetter() != firstLetterUpper) {
                cleanedList.add(letter);
            }
        }

        this.letters = cleanedList.toArray(new Letter[0]);
    }
}
