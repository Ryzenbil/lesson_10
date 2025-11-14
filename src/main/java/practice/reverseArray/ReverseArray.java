package practice.reverseArray;

import java.util.Arrays;

public class ReverseArray {

    public static String[] reverse(String[] strings) {
        //TODO: Напишите код, который меняет порядок расположения элементов внутри массива на обратный.
        String[] reversedText = new String[strings.length];
        for (int i = 0; i < strings.length / 2; i++) {
            String temp = strings[i];

            strings[i] = strings[strings.length - 1 - i];
            strings[strings.length - 1 - i] = temp;
        }
        return strings;
    }
}