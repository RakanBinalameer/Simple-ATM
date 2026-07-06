import java.util.Scanner;

public class ATM_Project {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Account account1 = new Account(10309815, "Rakan", 10000);
        Account account2 = new Account(20558392, "Abdullkhalek", 14000);
        Account account3 = new Account(31162318, "Hussam", 9000);

        while (true) {
            System.out.println("Welcome to the AHR bank");
            System.out.println("Choose your account (1, 2, 3, 4):");
            System.out.println("1: Rakan\n2: Abdullkhalek\n3: Hussam\n4: Administrator");

            String choice = input.next();

            if (choice.equals("1")) {
                account1.manageAccount(account2, account3);
            } else if (choice.equals("2")) {
                account2.manageAccount(account1, account3);
            } else if (choice.equals("3")) {
                account3.manageAccount(account1, account2);
            } else if (choice.equals("4")) {
                Account.showAdministratorMenu();
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }
}