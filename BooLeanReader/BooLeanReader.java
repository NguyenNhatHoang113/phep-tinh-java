import java.util.Scanner;

public class BooLeanReader {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a boolean value (true or false): ");

        if (scanner.hasNextBoolean()) {
            boolean value = scanner.nextBoolean();
            System.out.println("You entered: " + value);
        } else {
            System.out.println("Invalid input! Please enter either 'true' or 'false'.");
        }

        scanner.close();
    }
}
