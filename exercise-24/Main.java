import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        while (number <= 0) {
            System.out.print("Please enter a positive integer: ");
            number = input.nextInt();
        }

        int remaining = number;
        int digitCount = 0;

        while (remaining > 0) {
            digitCount++;
            remaining /= 10;
        }

        System.out.println(number + " has " + digitCount + " digits.");
        input.close();
    }
}
