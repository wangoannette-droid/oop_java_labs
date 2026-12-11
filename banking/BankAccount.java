package banking;
  public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "ACC-0000";
        this.accountHolder = "Unknown Holder";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor with validation
    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber.trim();
        this.accountHolder = accountHolder.trim();
        setAccountType(accountType);
        this.balance = initialBalance;
    }

    // 3. Appropriate getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // 4. Appropriate setters where necessary
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Error: Account holder name cannot be empty. Update aborted.");
            return;
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (accountType == null || (!accountType.equalsIgnoreCase("Savings") && !accountType.equalsIgnoreCase("Current"))) {
            System.out.println("Error: Account type must be 'Savings' or 'Current'. Defaulting to 'Savings'.");
            this.accountType = "Savings";
            return;
        }
        this.accountType = accountType.substring(0, 1).toUpperCase() + accountType.substring(1).toLowerCase();
    }

    // 5. deposit() method
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed for [" + accountNumber + "]: Amount must be greater than zero.");
            return false;
        }
        balance += amount;
        System.out.println("Deposited " + String.format("%.2f", amount) + " into [" + accountNumber + "]. New balance: " + String.format("%.2f", balance));
        return true;
    }

    // 6. withdraw() method
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed for [" + accountNumber + "]: Amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Withdrawal failed for [" + accountNumber + "]: Insufficient funds. Available balance: " + String.format("%.2f", balance));
            return false;
        }
        balance -= amount;
        System.out.println("Withdrew " + String.format("%.2f", amount) + " from [" + accountNumber + "]. New balance: " + String.format("%.2f", balance));
        return true;
    }

    // 7. displayAccountDetails() method
    public void displayAccountDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + String.format("%.2f", balance));
        System.out.println("----------------------------------------");
    }
}  
