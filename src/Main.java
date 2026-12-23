import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccount[] items = new BankAccount[3];
        items[0] = new BankAccount();
        items[0].setOwnerName("Sample A");
        items[1] = new BankAccount("Sample B", 10000, 5000);
        items[2] = new BankAccount("Sample C", 10000, 5000);

        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Display all objects");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check balance");
            System.out.println("5. Change withdrawalLimit");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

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

                case 2: {
                    BankAccount selected = findById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    System.out.print("Enter deposit amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.next();
                        break;
                    }
                    double amount = scanner.nextDouble();
                    if (selected.deposit(amount)) {
                        System.out.println("Accepted. Balance: " + selected.getBalance());
                    } else {
                        System.out.println("Rejected. Balance unchanged: " + selected.getBalance());
                    }
                    break;
                }

                case 3: {
                    BankAccount selected = findById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    System.out.print("Enter withdraw amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.next();
                        break;
                    }
                    double amount = scanner.nextDouble();
                    if (selected.withdraw(amount)) {
                        System.out.println("Accepted. Balance: " + selected.getBalance());
                    } else {
                        System.out.println("Rejected. Balance unchanged: " + selected.getBalance());
                    }
                    break;
                }

                case 4: {
                    BankAccount selected = findById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    System.out.println("Owner: " + selected.getOwnerName());
                    System.out.println("Current balance: " + selected.getBalance());
                    break;
                }

                case 5: {
                    BankAccount selected = findById(items, scanner);
                    if (selected == null) {
                        break;
                    }
                    System.out.print("Enter new withdrawal limit: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid limit.");
                        scanner.next();
                        break;
                    }
                    double newLimit = scanner.nextDouble();
                    double oldLimit = selected.getWithdrawalLimit();
                    selected.setWithdrawalLimit(newLimit);
                    if (selected.getWithdrawalLimit() == oldLimit && newLimit != oldLimit) {
                        System.out.println("Rejected. Limit unchanged: " + selected.getWithdrawalLimit());
                    } else {
                        System.out.println("Updated. Limit: " + selected.getWithdrawalLimit());
                    }
                    break;
                }

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Unknown option.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static BankAccount findById(BankAccount[] items, Scanner scanner) {
        System.out.print("Enter account ID: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid ID.");
            scanner.next();
            return null;
        }
        int searchId = scanner.nextInt();

        BankAccount selected = null;
        for (BankAccount item : items) {
            if (item.getAccountId() == searchId) {
                selected = item;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Object not found.");
        }
        return selected;
    }
}
