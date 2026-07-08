package ram;

class Bank {
    private Customer customer;

    public void createAccount(int accNo, String name) {
        customer = new Customer(name, new SavingsAccount(accNo, name));
        System.out.println("Account Created Successfully");
    }

    public Customer getCustomer() {
        return customer;
    }
}
