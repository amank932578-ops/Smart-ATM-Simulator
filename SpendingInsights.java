import java.util.ArrayList;

public class SpendingInsights {
    private double spendingLimit;

    public SpendingInsights(double spendingLimit) {
        this.spendingLimit = spendingLimit;
    }

    public double getSpendingLimit() {
        return spendingLimit;
    }

    public double calculateTotalWithdrawals(ArrayList<Transaction> transactions) {
        double total = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getType().equals("WITHDRAWAL")) {
                total += transaction.getAmount();
            }
        }

        return total;
    }

    public void showInsights(ArrayList<Transaction> transactions) {
        double totalWithdrawals = calculateTotalWithdrawals(transactions);
        double remainingLimit = spendingLimit - totalWithdrawals;

        System.out.println("\n---------- SPENDING INSIGHTS ----------");
        System.out.printf("Spending limit: Rs. %.2f%n", spendingLimit);
        System.out.printf("Total withdrawals: Rs. %.2f%n", totalWithdrawals);

        if (totalWithdrawals > spendingLimit) {
            System.out.printf("You crossed your limit by Rs. %.2f%n",
                    totalWithdrawals - spendingLimit);
            System.out.println("Alert: Please review your withdrawals.");
        } else {
            System.out.printf("Amount left before reaching the limit: Rs. %.2f%n",
                    remainingLimit);
            System.out.println("You are within your spending limit.");
        }
        System.out.println("---------------------------------------");
    }
}
