import java.util.ArrayList;
import java.util.List;

/**
 * Customer aggregates Account (hollow-diamond aggregation on the diagram).
 * Aggregation means Account objects can exist and be passed around
 * independently of a Customer — the Customer merely "holds" references to
 * them, it does not own their lifecycle the way composition would.
 *
 * Assumption (Figure 1 not available to me as an image): multiplicity is
 * Customer "1" -- "1..*" Account, i.e. one customer may hold one or more
 * accounts. Adjust addAccount()/the field if your actual diagram differs.
 */
public class Customer {

    private String customerId;
    private String name;
    private List<Account> accounts;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public String getName() {
        return name;
    }

    public String getCustomerId() {
        return customerId;
    }

    /**
     * Sum of the balances of all accounts held by this customer.
     */
    public double totalWorth() {
        double total = 0.0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    public void printAllStatements() {
        System.out.println("Statements for customer: " + name + " (" + customerId + ")");
        for (Account account : accounts) {
            System.out.println("  " + account.generateStatement());
        }
    }
}
