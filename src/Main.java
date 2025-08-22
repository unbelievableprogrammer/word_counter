import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Введите слова через пробел: ");
        String userInput = scanner.nextLine();


        System.out.println("n = ");
        int n = scanner.nextInt();

        String[] words = userInput.split("\\s+");

        HashMap<String, Integer> wordCounter = new HashMap<>();

        for (String word : words) {

            if (wordCounter.containsKey(word)) {
                int currentCount = wordCounter.get(word);
                wordCounter.put(word, currentCount + 1);
            } else
                wordCounter.put(word, 1);
        }

        System.out.println("\nРезультат: ");

        for (String word : wordCounter.keySet()) {
            int count = wordCounter.get(word);
            if (count == n)
                System.out.println(word);
        }

        scanner.close();
    }
}