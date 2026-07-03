/**
 * SavingsAccount extends Account (generalization arrow: SavingsAccount --|> Account)
 * Balance may never go below zero.
 */
public class SavingsAccount extends Account {

    private double interestRate; // percentage, e.g. 5 means 5%

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new IllegalStateException(
                "Withdrawal refused: savings account balance cannot go below zero.");
        }
        balance -= amount;
    }

    /**
     * Adds rate% of the current balance to the balance.
     */
    public void addInterest() {
        double interest = balance * (interestRate / 100.0);
        balance += interest;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public String generateStatement() {
        return String.format(
            "[Savings] Account No: %s | Balance: UGX %.2f | Interest Rate: %.1f%%",
            accountNumber, balance, interestRate);
    }
}
