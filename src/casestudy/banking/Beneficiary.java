package casestudy.banking;

public class Beneficiary {

    private String name;
    private int accountNumber;

    public Beneficiary(String name, int accountNumber) {
        this.name = name;
        this.accountNumber = accountNumber;
    }

    @Override
    public String toString() {
        return "Beneficiary: " + name + ", Account No: " + accountNumber;
    }
}
