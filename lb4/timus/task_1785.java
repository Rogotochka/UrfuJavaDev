package lr4.timus;

import java.util.Scanner;

public class task_1785 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int count = in.nextInt();

        if (count <= 4){
            System.out.print("few");
        } else if (count<=9) {
            System.out.print("several");
        } else if (count<=19) {
            System.out.print("pack");
        } else if (count<=49) {
            System.out.print("lots");
        } else if (count<=99) {
            System.out.print("horde");
        }else if (count<=249) {
            System.out.print("throng");
        }else if (count <= 499) {
            System.out.print("swarm");
        } else if (count <= 999) {
            System.out.print("zounds");
        } else {
            System.out.print("legion");
        }
        in.close();
    }
}
