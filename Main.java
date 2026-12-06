import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Aman Kumar", 5000.00);
        SpendingInsights insights = new SpendingInsights(5000.00);
        boolean running = true;

        System.out.println("====================================");
        System.out.println("       SMART ATM SIMULATOR");
        System.out.println("====================================");
        System.out.println("Welcome, " + account.getAccountHolder() + "!");

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.printf("Available balance: Rs. %.2f%n", account.getBalance());
                    break;
                case 2:
                    depositMoney(account);
                    break;
                case 3:
                    withdrawMoney(account, insights);
                    break;
                case 4:
                    account.showTransactionHistory();
                    break;
                case 5:
                    insights.showInsights(account.getTransactions());
                    break;
                case 6:
                    System.out.println("Thank you for using Smart ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n------------- ATM MENU -------------");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. View Transaction History");
        System.out.println("5. View Spending Insights");
        System.out.println("6. Exit");
        System.out.println("------------------------------------");
    }

    private static void depositMoney(BankAccount account) {
        double amount = readAmount("Enter amount to deposit: Rs. ");
        if (account.deposit(amount)) {
            System.out.println("Money deposited successfully.");
            System.out.printf("New balance: Rs. %.2f%n", account.getBalance());
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    private static void withdrawMoney(BankAccount account, SpendingInsights insights) {
        double amount = readAmount("Enter amount to withdraw: Rs. ");
        if (account.withdraw(amount)) {
            System.out.println("Please collect your cash.");
            System.out.printf("Remaining balance: Rs. %.2f%n", account.getBalance());

            double totalWithdrawals = insights.calculateTotalWithdrawals(account.getTransactions());
            if (totalWithdrawals > insights.getSpendingLimit()) {
                System.out.println("WARNING: Your total withdrawals have crossed the spending limit!");
            }
        } else {
            System.out.println("Withdrawal failed. Check the amount and available balance.");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readAmount(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                double amount = Double.parseDouble(input);
                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                }
                System.out.println("Enter an amount greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount, for example 500 or 250.50.");
            }
        }
    }
}
