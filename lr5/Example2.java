package lb5;

public class Example2 {
    char first = 'A';
    char last = 'F';

    public String printRange() {
        String text = "";

        for (int i = first; i <= last; i++) {
            text += (char) i;
        }

        System.out.println(text);
        return text;
        }

    static void main() {
        Example2 obj = new Example2();
        obj.printRange();
    }
}
