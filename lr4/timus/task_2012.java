package lr4.timus;

import java.util.Scanner;

public class task_2012 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int numoftask = in.nextInt();

        int diff = 12 - numoftask;

        int time = diff * 45;

        if (time<=240){
            System.out.print("YES");
        } else{
            System.out.print("NO");
        }

    }
}
