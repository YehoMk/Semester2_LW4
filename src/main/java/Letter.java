/**
 * Клас літери
 */
public class Letter{
    private char letter;

    /**
     * Конструктор літери
     *
     * @param letter символ літери
     */
    public Letter(char letter) {
        this.letter = letter;
    }

    public char getLetter() {
        return letter;
    }

    @Override
    public String toString() {
        return String.valueOf(letter);
    }
}
