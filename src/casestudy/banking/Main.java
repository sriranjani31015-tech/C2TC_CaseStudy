package casestudy.banking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {

            System.out.println("\n===== Banking System =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Create Goal");
            System.out.println("4. Add Transaction");
            System.out.println("5. Find Customer");
            System.out.println("6. List Accounts");
            System.out.println("7. List Transactions");
            System.out.println("8. Add Beneficiary");
            System.out.println("9. View Balance");
            System.out.println("10. List Beneficiaries");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    bank.addCustomer(id, sc.nextLine());
                }

                case 2 -> {
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    System.out.print("Enter Account Number: ");
                    bank.addAccount(cid, sc.nextInt());
                }

                case 3 -> {
                    System.out.print("Enter Account Number: ");
                    int acc = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Goal Name: ");
                    String g = sc.nextLine();
                    System.out.print("Enter Target Amount: ");
                    bank.addGoal(acc, g, sc.nextDouble());
                }

                case 4 -> {
                    System.out.println("1.Main Deposit  2.Main Withdraw  3.Goal Deposit  4.Goal Withdraw");
                    int t = sc.nextInt();
                    System.out.print("Enter Account Number: ");
                    int acc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    String g = null;
                    if (t == 3 || t == 4) {
                        System.out.print("Enter Goal Name: ");
                        g = sc.nextLine();
                    }
                    bank.addTransaction(acc, t, amt, g);
                }

                case 5 -> {
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    bank.findCustomerById(custId);
                }
                case 6 -> {
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    bank.listAccounts(custId);
                }

                case 7 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    bank.listTransactions(accNo);
                }
                
                case 8 -> {
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Beneficiary Name: ");
                    String b = sc.nextLine();
                    System.out.print("Enter Beneficiary Account Number: ");
                    bank.addBeneficiary(cid, b, sc.nextInt());
                }

              

                case 9 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    bank.viewBalance(accNo);
                }
                
                case 10 -> {
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    bank.listBeneficiaries(custId);
                }
                

                case 11 -> {
                    System.out.println("Thank you for using Banking System!");
                    sc.close();
                    return;
                }

                default -> System.out.println("❌ Invalid choice");
            }
        }
    }
} 
