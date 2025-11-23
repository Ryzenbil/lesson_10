package practice.reverseArray;

public class Main {

    // используя данный метод, вы можете использовать ваши методы, и проверить их работу на разных
    // значений для проверки и отладки
    public static void main(String[] args) {
        String line = "Каждый охотник желает знать, где сидит фазан";

        String[] words = line.split(" ");

        String[] reversed = ReverseArray.reverse(words);
        for (int i = 0; i < reversed.length; i++) {
            String word = reversed[i];
            System.out.print(word + " ");
        }

    }
}
