public class BankAccount {

    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // I’m keeping this simple so every account starts clean.
    public BankAccount() {
        this.balance = 0.0;
    }

    public BankAccount(String firstName, String lastName, int accountID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
        this.balance = 0.0;
    }

    public String deposit(double amount) {
        try {
            if (amount <= 0) {
                return "Deposit failed: amount must be greater than 0.";
            }
            balance += amount;
            return "Deposit successful.";
        } catch (Exception e) {
            return "Deposit failed.";
        }
    }

    public String withdrawal(double amount) {
        try {
            if (amount <= 0) {
                return "Withdrawal failed: amount must be greater than 0.";
            }
            if (amount > balance) {
                return "Withdrawal failed: insufficient funds.";
            }
            balance -= amount;
            return "Withdrawal successful.";
        } catch (Exception e) {
            return "Withdrawal failed.";
        }
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAccountID() { return accountID; }
    public void setAccountID(int accountID) { this.accountID = accountID; }

    public double getBalance() { return balance; }

    public String accountSummary() {
        return "Account Summary\n" +
                "Name: " + firstName + " " + lastName + "\n" +
                "Account ID: " + accountID + "\n" +
                "Balance: $" + String.format("%.2f", balance);
    }
}
