package lr5.timus;

import java.util.Scanner;

public class task_1877 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int firstLock = in.nextInt();
        int secondLock = in.nextInt();

        if (firstLock % 2 == 0 || secondLock % 2 != 0){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}
