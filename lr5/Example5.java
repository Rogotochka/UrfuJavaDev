package lb5;

public class Example5 {
    private int value;

    public Example5() {
        setValue();
    }

    public Example5(int value) {
        setValue(value);
    }

    public void setValue() {
        setValue(0);
    }

    public void setValue(int value) {
        if (value > 100) {
            this.value = 100;
        } else {
            this.value = value;
        }
    }

    public int getValue() {
        return value;
    }
    public static void main(String[] args) {
        Example5 obj = new Example5();

        obj.setValue(150);
        System.out.println(obj.getValue()); // 100

        obj.setValue(50);
        System.out.println(obj.getValue()); // 50

        obj.setValue();
        System.out.println(obj.getValue()); // 0
    }
}
