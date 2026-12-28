package lr4;

import java.util.Scanner;

public class Example8 {
    static void main() {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите текст для шифрования: ");
        String text = in.nextLine();
        System.out.print("Введите ключ: ");
        int key = in.nextInt();

        key = key % 26;
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 'a' && c <= 'z') {
                c = (char) ('a' + (c - 'a' + key) % 26);
            }

            result += c;
        }
        System.out.printf("Текст после преобразования:  %s\n",result);

        in.nextLine();

        while (true) {
            System.out.print("Выполнить обратное преобразование? (y/n): ");
            String answer = in.nextLine();

            if (answer.equals("y")) {
                String decrypted = "";

                for (int i = 0; i < result.length(); i++) {
                    char c = result.charAt(i);

                    if (c >= 'a' && c <= 'z') {
                        c = (char) ('a' + (c - 'a' - key + 26) % 26);
                    }

                    decrypted += c;
                }

                System.out.println("Расшифрованный текст: " + decrypted);
                break;
            }
            else if (answer.equals("n")) {
                System.out.println("До свидания!");
                break;
            }
            else {
                System.out.println("Введите корректный ответ");
            }
        }
    }
}
