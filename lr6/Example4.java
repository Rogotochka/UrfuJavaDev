package lr6;

public class Example4 {
    public static int doubleFactorial(int number) {
        int result = 1;
        for (int i = number; i >= 2; i -= 2) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("6!! = " + doubleFactorial(6));
    }
}
