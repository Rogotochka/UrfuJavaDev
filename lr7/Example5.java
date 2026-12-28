package lr7;

class MessageBase {
    private String text;

    public MessageBase(String text) {
        this.text = text;
    }

    protected String getText() {
        return text;
    }

    public void show() {
        System.out.println("MessageBase: " + text);
    }
}

class MessageWithNumber extends MessageBase {
    protected int number;

    public MessageWithNumber(String text, int number) {
        super(text);
        this.number = number;
    }

    public void show() {
        System.out.println("MessageWithNumber: " + getText() + ", " + number);
    }
}

class MessageWithSymbol extends MessageBase {
    protected char symbol;

    public MessageWithSymbol(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }

    public void show() {
        System.out.println("MessageWithSymbol: " + getText() + ", " + symbol);
    }
}

public class Example5 {
    public static void main(String[] args) {
        MessageBase base = new MessageBase("Основной класс");
        MessageWithNumber withNumber = new MessageWithNumber("Число", 12);
        MessageWithSymbol withSymbol = new MessageWithSymbol("Символ", 'A');

        base.show();
        withNumber.show();
        withSymbol.show();

        MessageBase reference = withNumber;
        reference.show();
    }
}
