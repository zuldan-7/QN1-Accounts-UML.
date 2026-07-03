public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer("CUST-001", "Amina Nakato");

        SavingsAccount savings = new SavingsAccount("SAV-1001", 200000.0, 5.0);
        CurrentAccount current = new CurrentAccount("CUR-2001", 50000.0, 100000.0);

        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("--- Initial statements ---");
        customer.printAllStatements();

        savings.deposit(50000.0);
        savings.addInterest(); // adds 5% of current balance
        System.out.println("\n--- After deposit + interest on savings ---");
        System.out.println(savings.generateStatement());

        current.withdraw(120000.0); // goes negative but within overdraft limit
        System.out.println("\n--- After overdraft withdrawal on current account ---");
        System.out.println(current.generateStatement());

        try {
            savings.withdraw(1000000.0); // should be refused, would go below zero
        } catch (IllegalStateException e) {
            System.out.println("\nExpected error caught: " + e.getMessage());
        }

        try {
            current.withdraw(50000.0); // should be refused, exceeds overdraft limit
        } catch (IllegalStateException e) {
            System.out.println("Expected error caught: " + e.getMessage());
        }

        System.out.println("\n--- Customer total worth ---");
        System.out.printf("Total worth of %s: UGX %.2f%n", customer.getName(), customer.totalWorth());
    }
}
