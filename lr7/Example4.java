package lr7;

class SymbolBase {
    public char symbol;

    public SymbolBase(char symbol) {
        this.symbol = symbol;
    }

    public SymbolBase(SymbolBase other) {
        symbol = other.symbol;
    }

    public String toString() {
        return "SymbolBase: " + symbol;
    }
}

class SymbolAndText extends SymbolBase {
    public String text;

    public SymbolAndText(char symbol, String text) {
        super(symbol);
        this.text = text;
    }

    public SymbolAndText(SymbolAndText other) {
        super(other);
        text = other.text;
    }

    public String toString() {
        return "SymbolAndText: " + symbol + ", " + text;
    }
}

class SymbolTextAndNumber extends SymbolAndText {
    public int number;

    public SymbolTextAndNumber(char symbol, String text, int number) {
        super(symbol, text);
        this.number = number;
    }

    public SymbolTextAndNumber(SymbolTextAndNumber other) {
        super(other);
        number = other.number;
    }

    public String toString() {
        return "SymbolTextAndNumber: " + symbol + ", " + text + ", " + number;
    }
}

public class Example4 {
    public static void main(String[] args) {
        SymbolTextAndNumber original = new SymbolTextAndNumber('J', "Java", 10);
        SymbolTextAndNumber copy = new SymbolTextAndNumber(original);

        System.out.println("Исходный объект: " + original);
        System.out.println("Копия: " + copy);
    }
}