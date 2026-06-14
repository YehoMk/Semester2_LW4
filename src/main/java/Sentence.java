import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Клас речення
 */
public class Sentence {
    private SentenceElement[] elements;


    /**
     * Конструктор речення на основі рядка
     *
     * @param sentenceString
     */
    public Sentence(String sentenceString) {
        ArrayList<SentenceElement> list = new ArrayList<>();
        Pattern pattern = Pattern.compile("[a-zA-Zа-яА-ЯіІїЇєЄґҐ']+|\\p{Punct}");
        Matcher matcher = pattern.matcher(sentenceString);

        while (matcher.find()) {
            String token = matcher.group();
            if (token.length() == 1 && Character.toString(token.charAt(0)).matches("\\p{Punct}")) {
                list.add(new Punctuation(token.charAt(0)));
            } else {
                list.add(new Word(token));
            }
        }
        this.elements = list.toArray(new SentenceElement[0]);
    }

    /**
     * Конструктор на основі масиву елементів речення, тобто слів та пунктуації
     *
     * @param elements масив об'єктів класів, що імплементують інтерфейс SentenceElement
     */
    public Sentence(SentenceElement[] elements) {
        this.elements = elements;
    }

    public SentenceElement[] getElements() {
        return elements;
    }


    /**
     * В кожному слові речення роибирає всі наступні входження першої літери цього слова
     *
     */
    public void processWordsInSentence() {
        for (SentenceElement element : elements) {
            if (element instanceof Word) {
                ((Word) element).removeFirstLetterRepeats();
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.length; i++) {
            sb.append(elements[i].toString());
            if (i < elements.length - 1 && elements[i] instanceof Word && elements[i + 1] instanceof Word) {
                sb.append(" ");
            }
            if (i < elements.length - 1 && elements[i] instanceof Punctuation && elements[i + 1] instanceof Word) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
