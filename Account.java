import java.util.Scanner;

public class Account {
    private int number;
    private String name;
    private double balance;
    private int numViewBalance = 0; 
    private int numDeposits = 0;
    private int numWithdraws = 0;
    private int numTransfers = 0;
    private double totalInAccount = 0;
    private double totalOutAccount = 0;
    public static double TotalCharges = 0;
    public static int TotalViewBalance = 0;
    public static int TotalDeposits = 0;
    public static int TotalWithdraws = 0;
    public static int TotalTransfers = 0;

    public Account(int number, String name, double balance) {
        this.number = number;
        this.name = name;
        this.balance = balance;
    }

    private boolean isAvailable(double amount) {
        return amount > 0 && amount <= balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            numDeposits++;
            totalInAccount += amount;
            TotalDeposits++;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        double fee = amount * 0.01;
        if (isAvailable(amount + fee)) {
            balance -= (amount + fee);
            numWithdraws++;
            totalOutAccount += (amount + fee);
            TotalCharges += fee;
            TotalWithdraws++;
            return true;
        }
        return false;
    }

    public boolean transfer(Account obj, double amount) {
        double fee = amount * 0.025;
        if (isAvailable(amount + fee)) {
            balance -= (amount + fee);
            obj.deposit(amount);
            TotalDeposits--;
            numTransfers++;
            totalOutAccount += (amount + fee);
            TotalCharges += fee;
            TotalTransfers++;
            return true;
        }
        return false;
    }

    public void displayBalance() {
        System.out.println("Balance: " + balance);
        numViewBalance++;
        TotalViewBalance++;
    }

    public void displayStatistics() {
        System.out.println("Account Statistics for " + name + ":");
        System.out.println("Number of View Balance: " + numViewBalance);
        System.out.println("Number of Deposits: " + numDeposits);
        System.out.println("Number of Withdrawals: " + numWithdraws);
        System.out.println("Number of Transfers: " + numTransfers);
        System.out.println("Total Money Deposited: " + totalInAccount);
        System.out.println("Total Money Withdrawn: " + totalOutAccount);
    }

    public void reset() {
        numViewBalance = 0;
        numDeposits = 0;
        numWithdraws = 0;
        numTransfers = 0;
        totalInAccount = 0;
        totalOutAccount = 0;
    }

    public void manageAccount(Account account2, Account account3) {
     Scanner input = new Scanner(System.in);
     reset();
        while (true) {
            System.out.println("1: View Balance");
            System.out.println("2: Deposit Money");
            System.out.println("3: Withdraw Money");
            System.out.println("4: Transfer Money");
            System.out.println("5: Exit");

            String action = input.next();
            if (action.equals("1")) {
                displayBalance();
            } else if (action.equals("2")) {
                System.out.println("Enter amount to deposit:");
                double amount = input.nextDouble();
                if (!deposit(amount)) {
                    System.out.println("Invalid amount.");
                }
            } else if (action.equals("3")) {
                System.out.println("Enter amount to withdraw:");
                double amount = input.nextDouble();
                if (!withdraw(amount)) {
                    System.out.println("Insufficient funds or invalid amount.");
                }
            } else if (action.equals("4")) {
                System.out.println("Transfer to:");
                System.out.println("1: " + account2.getName());
                System.out.println("2: " + account3.getName());
                 String target = input.next();
                System.out.println("Enter amount to transfer:");
                double amount = input.nextDouble();
                if (target.equals("1")) {
                    if (!transfer(account2, amount)) {
                        System.out.println("Insufficient funds or invalid amount.");
                    }
                    else {
                     System.out.println("Successfully transferred " + amount + " to " + account2.getName());
                    }
                } else if (target.equals("2")) {
                    if (!transfer(account3, amount)) {
                        System.out.println("Insufficient funds or invalid amount.");
                    }
                    else {
                     System.out.println("Successfully transferred " + amount + " to " + account3.getName());
                    }
                } else {
                    System.out.println("Invalid selection. Transfer canceled.");
                }
            } else if (action.equals("5")) {
                displayStatistics();
                reset();
                break;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    public static void showAdministratorMenu() {
     Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("Administrator Menu:");
            System.out.println("1: View Total Profit");
            System.out.println("2: Most Popular Operation");
            System.out.println("3: Exit");

            String adminChoice = input.next();
            if (adminChoice.equals("1")) {
                System.out.println("Total Profit: " + TotalCharges);
            } else if (adminChoice.equals("2")) {
             int maxOperations = Math.max(Math.max(TotalDeposits, TotalWithdraws), Math.max(TotalTransfers, TotalViewBalance));
             System.out.println("Most Popular Operation:");
             if (maxOperations == TotalDeposits) {
                    System.out.println("Deposits with " + TotalDeposits + " operations.");
              } if (maxOperations == TotalWithdraws) {
                    System.out.println("Withdrawals with " + TotalWithdraws + " operations.");
              } if (maxOperations == TotalTransfers) {
                    System.out.println("Transfers with " + TotalTransfers + " operations.");
              } if (maxOperations == TotalViewBalance) {
                    System.out.println("View Balance with " + TotalViewBalance + " operations.");
                }
            } else if (adminChoice.equals("3")) {
                break;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    public String getName() {
        return name;
    }
}