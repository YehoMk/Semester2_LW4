import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Клас тексту
 */
public class Text {
    private Sentence[] sentences;

    /**
     * Конструктор тексту на основі рядка
     *
     * @param textString
     */
    public Text(String textString) {
        String cleanedText = textString.replaceAll("[\\s\\t]+", " ").trim();
        ArrayList<Sentence> list = new ArrayList<>();
        Pattern pattern = Pattern.compile("[^\\.!?]+[\\.!?]+|$");
        Matcher matcher = pattern.matcher(cleanedText);

        while (matcher.find()) {
            list.add(new Sentence(matcher.group().trim()));
        }
        this.sentences = list.toArray(new Sentence[0]);
    }

    /**
     * Конструктор на основі масиву речень,
     *
     * @param sentences масив об'єктів класу Sentence
     */
    public Text(Sentence[] sentences) {
        this.sentences = sentences;
    }

    /**
     * В кожному слові тексту роибирає всі наступні входження першої літери цього слова
     *
     */
    public void processText() {
        for (Sentence sentence : sentences) {
            sentence.processWordsInSentence();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence sentence : sentences) {
            sb.append(sentence.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}
