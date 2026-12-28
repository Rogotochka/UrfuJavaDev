package lr6.timus;

import java.util.Scanner;

public class task_1787 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int k = in.nextInt();
        int n = in.nextInt();

        int carsInJam = 0;

        for (int i = 0; i < n; i++) {
            int arrived = in.nextInt();
            carsInJam = Math.max(0, carsInJam + arrived - k);
        }

        System.out.println(carsInJam);

        in.close();
    }
}
