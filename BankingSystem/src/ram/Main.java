package ram;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.View Balance");
            System.out.println("5.Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int acc = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    bank.createAccount(acc, name);
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    bank.getCustomer().getAccount().deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter Amount: ");
                    bank.getCustomer().getAccount().withdraw(sc.nextDouble());
                    break;

                case 4:
                    bank.getCustomer().getAccount().viewBalance();
                    break;

                case 5:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}