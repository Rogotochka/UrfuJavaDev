package lr6;

public class Example5 {
    public static int sumOfSquares(int number) {
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            int value = i;
            sum = sum + value * value;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Сумма квадратов до 5: " + sumOfSquares(5));
    }
}
