 package ram;
abstract class Account {
    protected int accountNumber;
    protected String customerName;
    protected double balance;

    public Account(int accountNumber, String customerName) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = 0;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public abstract void withdraw(double amount);

    public void viewBalance() {
        System.out.println("Balance: " + balance);
    }
}