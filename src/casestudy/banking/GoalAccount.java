package casestudy.banking;

public class GoalAccount {

    private String goalName;
    private double targetAmount;
    private double balance;
    private boolean completed;

    public GoalAccount(String goalName, double targetAmount) {
        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.balance = 0;
        this.completed = false;
    }

    public String getGoalName() {
        return goalName;
    }

    public double getTargetAmount() {
        return targetAmount;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void deposit(double amount) {
        balance += amount;
        if (!completed && balance >= targetAmount) {
            completed = true;
        }
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
