package lr6;

import java.util.Arrays;

public class Example7 {
    public static int[] characterCodes(char[] symbols) {
        int[] codes = new int[symbols.length];

        for (int i = 0; i < symbols.length; i++) {
            codes[i] = symbols[i];
        }
        return codes;
    }

    public static void main(String[] args) {
        char[] symbols = {'A', 'B', 'C'};
        int[] codes = characterCodes(symbols);

        System.out.println(Arrays.toString(codes));
    }
}
