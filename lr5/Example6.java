package lb5;

public class Example6 {
    private int min;
    private int max;

    public Example6(int value) {
        min = value;
        max = value;
    }
    public Example6(int a, int b){
        a = a;
        update(b);
    }
    public void update(int value){
        min = Math.min(min, value);
        max = Math.max(max, value);
    }

    public void update(int a, int b){
        update(a);
        update(b);
    }
    public void show() {
        System.out.println("min = " + min + ", max = " + max);
    }

    public static void main(String[] args) {
        // 6. Учитываем все ранее переданные значения
        Example6 limits = new Example6(8, 3);
        limits.show();                        // min = 3, max = 8
        limits.update(5);
        limits.show();                        // min = 3, max = 8
        limits.update(12, -2);
        limits.show();                        // min = -2, max = 12
    }
}
