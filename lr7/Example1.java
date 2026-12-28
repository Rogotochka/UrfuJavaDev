package lr7;

class TextBase {
    private String text;

    public TextBase(String text) {
        this.text = text;
    }

    protected String getText() {
        return text;
    }

    public String toString() {
        return "TextBase: " + text;
    }
}

class TextChild extends TextBase {
    private String secondText;

    public TextChild(String text) {
        super(text);
        secondText = "";
    }

    public TextChild(String text, String secondText) {
        super(text);
        this.secondText = secondText;
    }

    public String toString() {
        return "TextChild: " + getText() + ", " + secondText;
    }
}

public class Example1 {
    public static void main(String[] args) {
        TextBase first = new TextBase("Привет");
        TextChild second = new TextChild("Java", "наследование");

        System.out.println(first);
        System.out.println(second);
    }
}
