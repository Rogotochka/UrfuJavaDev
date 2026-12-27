package lb5;

public class Example4 {
    char symbol;
    int num;

    public Example4(int number, char sym){
        num = number;
        symbol = sym;
    }
    public Example4(double value){
        int code = (int) value;
        symbol = (char) code;
        num = (int) (value * 100) % 100;
    }

    public static void main(String[] args){
        Example4 pair = new Example4(25, 'B');
        Example4 decimal = new Example4(65.1267);
        System.out.println(pair.symbol + " " + pair.num);       // B 25
        System.out.println(decimal.symbol + " " + decimal.num); // A 12
    }
}
