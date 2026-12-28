package lr7;

class NumberBase {
    public int number;

    public NumberBase(int number) {
        this.number = number;
    }

    public void setValue(int number) {
        this.number = number;
    }

    public String toString() {
        return "NumberBase: " + number;
    }
}

class NumberAndSymbol extends NumberBase {
    public char symbol;

    public NumberAndSymbol(int number, char symbol) {
        super(number);
        this.symbol = symbol;
    }

    public void setValue(int number, char symbol) {
        super.setValue(number);
        this.symbol = symbol;
    }

    public String toString() {
        return "NumberAndSymbol: " + number + ", " + symbol;
    }
}

class NumberSymbolAndText extends NumberAndSymbol {
    public String text;

    public NumberSymbolAndText(int number, char symbol, String text) {
        super(number, symbol);
        this.text = text;
    }

    public void setValue(int number, char symbol, String text) {
        super.setValue(number, symbol);
        this.text = text;
    }

    public String toString() {
        return "NumberSymbolAndText: " + number + ", " + symbol + ", " + text;
    }
}

public class Example3 {
    public static void main(String[] args) {
        NumberBase first = new NumberBase(7);
        NumberAndSymbol second = new NumberAndSymbol(8, 'A');
        NumberSymbolAndText third = new NumberSymbolAndText(9, 'B', "Java");

        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }
}
