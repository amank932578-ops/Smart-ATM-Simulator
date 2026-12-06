import java.util.ArrayList;

public class BankAccount {
    private String accountHolder;
    private double balance;
    private ArrayList<Transaction> transactions;

    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public boolean deposit(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || !Double.isFinite(amount) || amount > balance) {
            return false;
        }

        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount));
        return true;
    }

    public void showTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("\n--------- TRANSACTION HISTORY ---------");
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }
        System.out.println("---------------------------------------");
    }
}
