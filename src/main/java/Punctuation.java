/**
 * Клас пунктуації, що є елементом речення
 */
public class Punctuation implements SentenceElement{
    private char punctuation;

    /**
     * Конструктор пунктуації
     *
     * @param punctuation символ пунктцації
     */
    public Punctuation(char punctuation) {
        this.punctuation = punctuation;
    }

    public char getPunctuation() {
        return punctuation;
    }

    @Override
    public String toString() {
        return String.valueOf(punctuation);
    }
}
