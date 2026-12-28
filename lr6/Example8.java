package lr6;

public class Example8 {
    public static float average(int[] numbers) {
        long sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        float result = sum / numbers.length;
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6};
        System.out.println("Среднее: " + average(numbers));
    }
}
