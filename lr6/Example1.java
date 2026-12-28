package lr6;

public class Example1 {
    private char symbol;
    private String text = "";

    public void setValue(char value){
        symbol = value;
    }

    public void setValue(String value){
        text = value;
    }

    public void setValue(char[] values){
        if (values.length == 1){
            symbol = values[0];
        }
        else {
            text = new String(values);
        }
    }

    static void main() {
        Example1 example = new Example1();

        example.setValue('A');
        example.setValue("Java");
        example.setValue(new char[] {'O', 'K'});

        System.out.println("Символ: " + example.symbol);
        System.out.println("Текст: " + example.text);
    }
}