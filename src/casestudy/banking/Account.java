package casestudy.banking;

import java.util.ArrayList;

public class Account {

    private int accountNumber;
    private double balance; // MAIN ACCOUNT

    private ArrayList<GoalAccount> goals = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    // ================= MAIN ACCOUNT =================

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit to Main Account", amount));
        System.out.println("✅ Deposited ₹" + amount + " to Main Account");
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw from Main Account", amount));
            System.out.println("✅ Withdrawn ₹" + amount + " from Main Account");
            return true;
        }
        System.out.println("❌ Insufficient Main Balance");
        return false;
    }

    // ================= GOALS =================

    public void addGoal(GoalAccount goal) {
        goals.add(goal);
        System.out.println("🎯 Goal '" + goal.getGoalName() + "' created successfully");
    }

    public boolean depositToGoal(String goalName, double amount) {
        for (GoalAccount g : goals) {
            if (g.getGoalName().equalsIgnoreCase(goalName)) {
                g.deposit(amount);
                transactions.add(new Transaction("Deposit to Goal: " + goalName, amount));
                System.out.println("✅ Deposited ₹" + amount + " to Goal '" + goalName + "'");

                if (g.isCompleted()) {
                    System.out.println("🎉🎯 CONGRATULATIONS!");
                    System.out.println("🎯 Goal '" + goalName + "' has been ACHIEVED!");
                }
                return true;
            }
        }
        System.out.println("❌ Goal not found");
        return false;
    }

    public boolean withdrawFromGoal(String goalName, double amount) {
        for (GoalAccount g : goals) {

            if (g.getGoalName().equalsIgnoreCase(goalName)) {

                if (!g.isCompleted()) {
                    System.out.println("❌ Goal '" + goalName + "' is NOT completed yet.");
                    System.out.println("ℹ️ Withdrawal allowed only after goal completion.");
                    return false;
                }

                if (g.withdraw(amount)) {
                    transactions.add(new Transaction("Withdraw from Goal: " + goalName, amount));
                    System.out.println("✅ Withdrawn ₹" + amount + " from Goal '" + goalName + "'");
                    return true;
                }

                System.out.println("❌ Insufficient Goal Balance");
                return false;
            }
        }

        System.out.println("❌ Goal not found");
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Account No: ").append(accountNumber)
          .append("\nMain Balance: ₹").append(balance);

        if (goals.isEmpty()) {
            sb.append("\nNo Goals Created");
        } else {
            for (GoalAccount g : goals) {
                sb.append("\n").append(g);
            }
        }
        return sb.toString();
    }
}
