
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Bank Name: ");
        String bankName = sc.nextLine();
        System.out.println("Enter User ID: ");
        int userId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter User Name: ");
        String userName = sc.nextLine();
        System.out.println("Enter Account Number: ");
        long accountNumber = sc.nextLong();
        sc.nextLine();
        System.out.println("Enter Account Type: ");
        String accountType = sc.nextLine();
        System.out.println("Enter Balance: ");
        double balance = sc.nextDouble();
        Bank b1 = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        int choice;
        do {
            System.out.println("===============MENU===============");
            System.out.println("\n1. Display Complete Details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");
            System.out.println("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {

                case 1:
                    b1.displayBankDetails();
                    b1.displayUserDetails();
                    b1.displayAccountDetails();
                    break;

                case 2:
                    System.out.println("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    boolean deposited = b1.deposit(depositAmount);

                    if (deposited) {
                        System.out.println("Amount Deposited Successfully.");
                        System.out.println("Available Balance: " + b1.checkbalance());
                    } else {
                        System.out.println("Deposit Correct Amount of Money.");
                    }
                    break;

                case 3:
                    System.out.println("Enter Withdraw Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    boolean withdrawn = b1.withdraw(withdrawAmount);

                    if (withdrawn) {
                        System.out.println("Amount Withdrawn Successfully.");
                        System.out.println("Available Balance: " + b1.checkbalance());
                    } else {
                        System.out.println("Withdraw Correct Amount of Money.");
                    }
                    break;

                case 4:
                    double balanceAmount = b1.checkbalance();
                    System.out.println("Available Balance: " + balanceAmount);
                    break;

                case 5:
                    String account = b1.createAccountSummary();
                    System.out.println("Account Summary:\n" + account);
                    break;

                case 6:
                    System.out.println("Enter Minimum Balance: ");
                    double minimumBalance = sc.nextDouble();

                    boolean minimumBalanceStatus
                            = b1.hasMinumumBalance(minimumBalance);

                    if (minimumBalanceStatus) {
                        System.out.println("Minimum Balance is maintained.");
                    } else {
                        System.out.println("Minimum Balance is not maintained.");
                    }
                    break;

                case 0:
                    System.out.println("Thanks for using the Bank Application...");
                    break;

                default:
                    System.out.println("Enter the options from the Menu.");
            }

        } while (choice != 0);

        sc.close();
    }
}
