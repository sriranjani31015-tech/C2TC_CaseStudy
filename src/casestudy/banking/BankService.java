package casestudy.banking;

import java.util.ArrayList;

public class BankService {

    private ArrayList<Customer> customers = new ArrayList<>();

    // ================= HELPERS =================

    private Customer getCustomer(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id)
                return c;
        }
        return null;
    }

    private boolean customerExists(int id) {
        return getCustomer(id) != null;
    }

    private boolean accountExists(int accNo) {
        for (Customer c : customers) {
            for (Account a : c.getAccounts()) {
                if (a.getAccountNumber() == accNo)
                    return true;
            }
        }
        return false;
    }

    private Account findAccount(int accNo) {
        for (Customer c : customers) {
            for (Account a : c.getAccounts()) {
                if (a.getAccountNumber() == accNo)
                    return a;
            }
        }
        return null;
    }

    // ================= CUSTOMER =================

    public void addCustomer(int id, String name) {

        if (id <= 0) {
            System.out.println("❌ Customer ID must be positive");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ Customer name cannot be empty");
            return;
        }

        if (customerExists(id)) {
            System.out.println("❌ Customer ID already exists");
            return;
        }

        customers.add(new Customer(id, name));
        System.out.println("✅ Customer added");
    }

    public Customer findCustomerById(int id) {
        Customer c = getCustomer(id);
        if (c == null) {
            System.out.println("❌ Customer not found");
            return null;
        }
        System.out.println(c);
        return c;
    }

    // ================= ACCOUNT =================

    public void addAccount(int customerId, int accNo) {

        if (accNo <= 0) {
            System.out.println("❌ Account number must be positive");
            return;
        }

        if (accountExists(accNo)) {
            System.out.println("❌ Account number already exists");
            return;
        }

        Customer c = getCustomer(customerId);
        if (c == null) {
            System.out.println("❌ Customer not found");
            return;
        }

        c.addAccount(new Account(accNo));
        System.out.println("✅ Main Account created");
    }

    public void listAccounts(int customerId) {
        Customer c = getCustomer(customerId);
        if (c != null) {
            for (Account a : c.getAccounts()) {
                System.out.println(a);
            }
        }
    }

    // ================= GOALS =================

    public void addGoal(int accNo, String goalName, double target) {

        if (target <= 0) {
            System.out.println("❌ Target must be greater than zero");
            return;
        }

        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("❌ Account not found");
            return;
        }

        acc.addGoal(new GoalAccount(goalName, target));
    }

    // ================= TRANSACTIONS =================

    public void addTransaction(int accNo, int type, double amount, String goalName) {

        if (amount <= 0) {
            System.out.println("❌ Amount must be greater than zero");
            return;
        }

        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("❌ Account not found");
            return;
        }

        switch (type) {
            case 1 -> acc.deposit(amount);
            case 2 -> acc.withdraw(amount);
            case 3 -> acc.depositToGoal(goalName, amount);
            case 4 -> acc.withdrawFromGoal(goalName, amount);
            default -> System.out.println("❌ Invalid transaction option");
        }
    }

    public void listTransactions(int accNo) {
        Account acc = findAccount(accNo);
        if (acc != null) {
            for (Transaction t : acc.getTransactions()) {
                System.out.println(t);
            }
        }
    }

    public void viewBalance(int accNo) {
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.println(acc);
        }
    }

    // ================= BENEFICIARY =================

    public void addBeneficiary(int custId, String name, int accNo) {
        Customer c = getCustomer(custId);
        if (c != null) {
            c.addBeneficiary(new Beneficiary(name, accNo));
            System.out.println("✅ Beneficiary added");
        }
    }

    public void listBeneficiaries(int custId) {
        Customer c = getCustomer(custId);
        if (c != null) {
            for (Beneficiary b : c.getBeneficiaries()) {
                System.out.println(b);
            }
        }
    }
}
