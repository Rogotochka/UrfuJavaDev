package lr6;

import java.util.Arrays;

public class Example6 {
    public static int[] firstElements(int[] source, int count) {
        if (count < 0) {
            count = 0;
        }

        int resultLength = count;
        if (count > source.length) {
            resultLength = source.length;
        }

        int[] result = new int[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = source[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40};
        int[] result = firstElements(numbers, 2);

        System.out.println(Arrays.toString(result));
    }
}
