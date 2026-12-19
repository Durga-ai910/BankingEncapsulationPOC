
package banking;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CREATE BANK ACCOUNT =====");

        System.out.print("Enter account number: ");
        long accountNumber = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(accountNumber, name, balance);

        BankingOperations operations = new BankingOperations();
        operations.start(account);

        sc.close();
    }
}
