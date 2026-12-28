package lr7;

class TextBase2 {
    private String text;

    public TextBase2(String text) {
        this.text = text;
    }

    public void setValue(String text) {
        this.text = text;
    }

    public int getLength() {
        return text.length();
    }

    protected String getText() {
        return text;
    }
}

class TextAndNumber extends TextBase2 {
    public int number;

    public TextAndNumber(int number, String text) {
        super(text);
        this.number = number;
    }

    public void setValue() {
        super.setValue("");
        number = 0;
    }

    public void setValue(String text) {
        super.setValue(text);
    }

    public void setValue(int number) {
        this.number = number;
    }

    public void setValue(String text, int number) {
        super.setValue(text);
        this.number = number;
    }

    public String toString() {
        return "TextAndNumber: " + getText() + ", " + number;
    }
}

public class Example2 {
    public static void main(String[] args) {
        TextAndNumber item = new TextAndNumber(5, "Пример");
        System.out.println("Длина текста: " + item.getLength());

        item.setValue("Новый текст", 10);
        System.out.println(item);
    }
}