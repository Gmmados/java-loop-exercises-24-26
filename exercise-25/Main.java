import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;

        do {
            System.out.println("\nMenu");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Add selected.");
                    break;
                case 2:
                    System.out.println("Subtract selected.");
                    break;
                case 3:
                    System.out.println("Multiply selected.");
                    break;
                case 4:
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 4.");
            }
        } while (option != 4);

        input.close();
    }
}
