import java.util.Scanner;

public class Main {

    public static String rot13(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {

            if (c >= 'A' && c <= 'Z') {
                char shifted = (char) (c + 13);
                if (shifted > 'Z') {
                    shifted -= 26;
                }
                result.append(shifted);

            } else if (c >= 'a' && c <= 'z') {
                char shifted = (char) (c + 13);
                if (shifted > 'z') {
                    shifted -= 26;
                }
                result.append(shifted);

            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- ROT13 Cipher Tool ---");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Enter choice (1 or 2): ");
        String choice = scanner.nextLine();

        System.out.print("Enter your message: ");
        String message = scanner.nextLine();

        String result;

        if (choice.equals("1")) {
            result = rot13(message);
            System.out.println("Encrypted Text: " + result);

        } else if (choice.equals("2")) {
            // ROT13 decryption is the same as encryption
            result = rot13(message);
            System.out.println("Decrypted Text: " + result);

        } else {
            System.out.println("Invalid choice! Please choose 1 or 2.");
        }

        scanner.close();
    }
}
