import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GeneralTest {

    @Test
    public void testWord_StringConstructor() {
        Word word = new Word("Текст");
        assertEquals("Текст", word.toString());
    }

    @Test
    public void testWord_LetterArrayConstructor() {
        Word word = new Word(new Letter[]{new Letter('Т'), new Letter('е'), new Letter('к'), new Letter('с'), new Letter('т')});
        assertEquals("Текст", word.toString());
    }

    @Test
    public void testWord_RemoveFirstLetterRepeats() {
        Word word = new Word("Текст");
        word.removeFirstLetterRepeats();
        assertEquals("Текс", word.toString());
    }

    @Test
    public void testSentence_StringConstructor() {
        Sentence sentence = new Sentence("Речення, що написано для тестування.");
        assertEquals("Речення, що написано для тестування.", sentence.toString());
    }

    @Test
    public void testSentence_SentenceElementArrayConstructor() {
        Sentence sentence = new Sentence(new SentenceElement[]{new Word("Речення"), new Punctuation(','), new Word("що"), new Word("написано"), new Word("для"), new Word("тестування"), new Punctuation('.')});
        assertEquals("Речення, що написано для тестування.", sentence.toString());
    }

    @Test
    public void testSentence_ProcessWordsInSentence() {
        Sentence sentence = new Sentence("Речення, що написано для тестування.");
        sentence.processWordsInSentence();
        assertEquals("Речення, що написао для тесування.", sentence.toString());
    }

    @Test
    public void testText_StringConstructor() {
        Text text = new Text("Текст, для тестування. Другее    реченнряРрр!");
        assertEquals("Текст, для тестування. Другее реченнряРрр!", text.toString());
    }

    @Test
    public void testText_SentenceArrayConstructor() {
        Text text = new Text(new Sentence[]{new Sentence("Текст, для тестування."), new Sentence("Другее    реченнряРрр!")});
        assertEquals("Текст, для тестування. Другее реченнряРрр!", text.toString());
    }

    @Test
    public void testText_ProcessText() {
        Text text = new Text("Текст, для тестування. Другее    реченнряРрр!");
        text.processText();
        assertEquals("Текс, для тесування. Другее речення!", text.toString());
    }
}
