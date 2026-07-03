/**
 * CurrentAccount extends Account (generalization arrow: CurrentAccount --|> Account)
 * Balance may go negative, but not beyond the overdraft limit.
 */
public class CurrentAccount extends Account {

    private double overdraftLimit; // stored as a positive number, e.g. 500.0

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        double prospectiveBalance = balance - amount;
        if (prospectiveBalance < -overdraftLimit) {
            throw new IllegalStateException(
                "Withdrawal refused: would exceed overdraft limit of UGX " + overdraftLimit);
        }
        balance = prospectiveBalance;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public String generateStatement() {
        return String.format(
            "[Current] Account No: %s | Balance: UGX %.2f | Overdraft Limit: UGX %.2f",
            accountNumber, balance, overdraftLimit);
    }
}
