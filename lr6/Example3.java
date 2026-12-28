package lr6;

public class Example3 {
    public static int maximum(int[] numbers) {
        int result = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            if (number > result) {
                result = number;
            }
        }
        return result;
    }

    public static int minimum(int[] numbers) {
        int result = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            if (number < result) {
                result = number;
            }
        }
        return result;
    }

    public static int average(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        int result = sum / numbers.length;
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 8, 2, 6};

        System.out.println("Максимум: " + maximum(numbers));
        System.out.println("Минимум: " + minimum(numbers));
        System.out.println("Среднее: " + average(numbers));
    }
}
