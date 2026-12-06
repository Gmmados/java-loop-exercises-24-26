import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double mark;

        do {
            System.out.print("Enter a mark between 0 and 100: ");
            mark = input.nextDouble();

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Please try again.");
            }
        } while (mark < 0 || mark > 100);

        System.out.println("Valid mark: " + mark);
        input.close();
    }
}
