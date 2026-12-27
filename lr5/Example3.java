package lb5;

public class Example3 {
    int x;
    int y;

    public Example3() {
        x=0;
        y=0;
    }

    public Example3(int a) {
        x=a;
        y=0;
    }

    public Example3(int a, int b) {
        x = a;
        y = b;
    }

    public static void main(String[] args) {
        Example3 a = new Example3();
        Example3 b = new Example3(7);
        Example3 c = new Example3(3, 9);
        System.out.println(a.x + " " + a.y);  // 0 0
        System.out.println(b.x + " " + b.y);  // 7 0
        System.out.println(c.x + " " + c.y);  // 3 9
    }
}
