package lr7.timus;

import java.util.Scanner;

public class Task_2066 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int num1 = a - b - c;
        int num2 = a - b * c;
        int result = Math.min(num1, num2);
        System.out.println(result);

        in.close();
    }
}
