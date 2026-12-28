package lr6;

import java.util.Arrays;

public class Example10 {
    // Возвращает массив: сначала максимум, затем минимум.
    public static int[] maximumAndMinimum(int... numbers) {
        int maximum = numbers[0];
        int minimum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            if (number > maximum) {
                maximum = number;
            }
            if (number < minimum) {
                minimum = number;
            }
        }

        return new int[] {maximum, minimum};
    }

    public static void main(String[] args) {
        int[] result = maximumAndMinimum(5, 2, 9, -1);
        System.out.println(Arrays.toString(result));
    }
}
