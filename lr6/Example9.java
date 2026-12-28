package lr6;

public class Example9 {
    public static void reverse(char[] symbols) {
        int left = 0;
        int right = symbols.length - 1;

        while (left < right) {
            char temporary = symbols[left];
            symbols[left] = symbols[right];
            symbols[right] = temporary;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] symbols = {'J', 'a', 'v', 'a'};
        reverse(symbols);

        System.out.println(new String(symbols));
    }
}
