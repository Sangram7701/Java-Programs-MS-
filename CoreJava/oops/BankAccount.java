class BankAccount
{
    // Instance Variables
    int accountNumber;
    String accountHolderName;
    double balance;

    // Static Variable
    static String bankName = "State Bank of India";

    // Constructor
    BankAccount(int accNo, String holderName, double initialBalance)
    {
        accountNumber = accNo;
        accountHolderName = holderName;
        balance = initialBalance;
    }

    // Instance Method - deposit money
    void deposit(double amount)
    {
        balance = balance + amount;
        System.out.println(amount + " deposited successfully.");
    }

    // Instance Method - withdraw money
    void withdraw(double amount)
    {
        if(balance >= amount)
        {
            balance = balance - amount;
            System.out.println(amount + " withdrawn successfully.");
        }
        else
        {
            System.out.println("Insufficient Balance!");
        }
    }

    // Instance Method - display account details
    void displayAccountDetails()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Bank: " + bankName);
        System.out.println("---------------------------");
    }

    // Static Method - to change bank name
    static void changeBankName(String newName)
    {
        bankName = newName;
    }

    // Main Function
    public static void main(String[] args)
    {
        // Object creation
        BankAccount acc1 = new BankAccount(1001, "Ankit Sharma", 5000);
        BankAccount acc2 = new BankAccount(1002, "Priya Singh", 10000);

        // Displaying initial details
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Deposit and Withdraw operations
        acc1.deposit(2000);  // depositing money
        acc2.withdraw(3000); // withdrawing money

        // Display after transactions
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Change Bank Name using Static Method
        BankAccount.changeBankName("HDFC Bank");

        System.out.println("--- After changing Bank Name ---");

        // Display again to see changed bank name
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
}
