package practice.reverseArray;

public class ReverseArray {

    public static String[] reverse(String[] strings) {
        //TODO: Напишите код, который меняет порядок расположения элементов внутри массива на обратный.

        int left = 0;
        int right = strings.length-1;
        while(left<right){
            String temp = strings[left];
            strings[left] = strings[right];
            strings[right] = temp;

            left++;
            right--;
        }

        return strings;
    }

}