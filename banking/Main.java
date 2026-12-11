package banking;

public class Main {
    public static void main(String[] args) {
        // Creating objects using constructors (parameterised and default)
        BankAccount acc1 = new BankAccount("ACC-1001", "Amina Ochieng", "Savings", 15000.00);
        BankAccount acc2 = new BankAccount("ACC-1002", "Brian Kamau", "Current", 5000.00);
        BankAccount acc3 = new BankAccount();

        System.out.println("=== Initial Account Details ===");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Accessing account information using getters
        System.out.println("\n=== Getter Check ===");
        System.out.println("Account 1 Holder: " + acc1.getAccountHolder() + " | Balance: " + acc1.getBalance());
        System.out.println("Default Account Number: " + acc3.getAccountNumber());

        // Modifying appropriate attributes using setters
        System.out.println("\n=== Updating Attributes via Setters ===");
        acc2.setAccountType("Savings");
        acc2.setAccountHolder("Brian Mwangi Kamau");
        acc2.setAccountHolder("   "); // Invalid: empty name rejected

        // Valid and invalid deposits
        System.out.println("\n=== Deposit Transactions ===");
        acc1.deposit(4500.00);  // Valid
        acc1.deposit(0.0);      // Invalid: non-positive
        acc1.deposit(-200.00);  // Invalid: negative

        // Valid and invalid withdrawals
        System.out.println("\n=== Withdrawal Transactions ===");
        acc2.withdraw(2000.00);   // Valid
        acc2.withdraw(9000.00);   // Invalid: exceeds balance
        acc2.withdraw(-500.00);   // Invalid: non-positive

        // Final account states
        System.out.println("\n=== Final Account Details ===");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Demonstrating invalid constructor arguments
        System.out.println("\n=== Invalid Constructor Test ===");
        try {
            new BankAccount("", "Grace Wanjiku", "Savings", 1000.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught expected error: " + ex.getMessage());
        }
    }
}
    

