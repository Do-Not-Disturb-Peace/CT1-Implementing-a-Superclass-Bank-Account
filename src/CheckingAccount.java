public class CheckingAccount extends BankAccount {

    private double interestRate;
    private static final double OVERDRAFT_FEE = 30.0; // I’ll just hard-code the $30 fee.

    public CheckingAccount() {
        super();
        this.interestRate = 0.0;
    }

    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public String processWithdrawal(double amount) {
        try {
            if (amount <= 0) {
                return "Withdrawal failed: amount must be greater than 0.";
            }

            double newBalance = getBalance() - amount;

            if (newBalance < 0) {
                newBalance -= OVERDRAFT_FEE;
            }

            setBalance(newBalance);
            return "Withdrawal processed.";
        } catch (Exception e) {
            return "Withdrawal failed.";
        }
    }

    public String displayAccount() {
        return accountSummary() +
                "\nInterest Rate: " + interestRate + "%";
    }
}

