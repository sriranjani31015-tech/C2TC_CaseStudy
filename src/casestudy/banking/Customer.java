package casestudy.banking;

import java.util.ArrayList;

public class Customer {

    private int customerId;
    private String name;

    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Beneficiary> beneficiaries = new ArrayList<>();

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public ArrayList<Beneficiary> getBeneficiaries() {
        return beneficiaries;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void addBeneficiary(Beneficiary b) {
        beneficiaries.add(b);
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId + ", Name: " + name;
    }
}
