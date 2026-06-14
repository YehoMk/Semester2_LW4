import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        // Введення даних
        try {
            Scanner scannerObj = new Scanner(System.in);
            System.out.println("Введіть текст: ");
            String textInput = scannerObj.nextLine();
            System.out.println("-------------------------------");
            Text text = new Text(textInput);

            // Обрахунки
            text.processText();

            // Виведення даних
            System.out.println(text);
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка задання тексту: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}
