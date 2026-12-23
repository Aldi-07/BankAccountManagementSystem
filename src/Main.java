import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Step 9: Create and display three objects
        BankAccount[] items = new BankAccount[3];

        items[0] = new BankAccount();
        items[0].setOwnerName("Sample A");
        items[0].setWithdrawalLimit(5000);

        items[1] = new BankAccount("Sample B", 10000, 5000);
        items[2] = new BankAccount("Sample C", 10000, 5000);

        System.out.println("=== Initial accounts ===");
        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }

        // Step 10: Interactive menu
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bank Account Menu ---");
            System.out.println("1. Display all objects");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check balance");
            System.out.println("5. Change withdrawalLimit");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
                choice = -1;
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    for (BankAccount item : items) {
                        System.out.println(item);
                    }
                    break;
                case 2:
                    System.out.println("Deposit selected (Step 11 will add search by ID).");
                    break;
                case 3:
                    System.out.println("Withdraw selected (Step 11 will add search by ID).");
                    break;
                case 4:
                    System.out.println("Check balance selected (Step 11 will add search by ID).");
                    break;
                case 5:
                    System.out.println("Change withdrawalLimit selected (Step 11 will add search by ID).");
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Wrong option. Choose 0 to 5.");
            }
        } while (choice != 0);

        scanner.close();
    }
}