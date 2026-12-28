package lr6;

public class Example2 {
        private static int counter = 0;

        public static void showAndIncrease() {
            System.out.println(counter);
            counter++;
        }

        public static void main(String[] args) {
            showAndIncrease();
            showAndIncrease();
            showAndIncrease();
        }
}
