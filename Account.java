/**
 * «abstract» Account
 * Implements Statement (generalization: realization of the interface).
 * accountNumber and balance are protected (#) so subclasses can access them
 * directly, matching the diagram's visibility markers.
 */
public abstract class Account implements Statement {

    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    /**
     * {abstract} withdraw — each concrete account type enforces its own
     * withdrawal rule (no overdraft for SavingsAccount, limited overdraft
     * for CurrentAccount), so this must be implemented by subclasses.
     */
    public abstract void withdraw(double amount);

    /**
     * Sensible default implementation of the Statement contract.
     * Subclasses may override if they want a richer statement.
     */
    @Override
    public String generateStatement() {
        return String.format("Account No: %s | Balance: UGX %.2f", accountNumber, balance);
    }
}
