 package ram; 
class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String customerName) {
        super(accountNumber, customerName);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}