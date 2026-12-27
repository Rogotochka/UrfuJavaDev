package lb5;

public class Example1 {
    private char symbol;

    public void setSymbol(char Symbol) {
        this.symbol = symbol;
    }

    public int getCode(){
        return symbol;
    }

    public void show(){
        System.out.println(symbol + " " + getCode());
    }
}
