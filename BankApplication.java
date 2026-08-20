
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of Accounts: ");
        int numberOfAccounts = sc.nextInt();
        sc.nextLine();
        Bank[] bankAccounts = new Bank[numberOfAccounts];
        for (int i = 0; i <= bankAccounts.length - 1; i++) {
            System.out.println(" ");
            System.out.println("User: " + (i + 1));
            System.out.println(" ");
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
            sc.nextLine();
            bankAccounts[i] = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        }
        int choice;

        do {
            System.out.println("===============MENU===============");
            System.out.println("1. Display All Account Details");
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
                    for (int j = 0; j <= bankAccounts.length - 1; j++) {
                        bankAccounts[j].displayCompleteDetails();
                    }
                    break;
                case 2:
                    System.out.println("Enter the Account Number: ");
                    long selectedAccountNumber = sc.nextLong();
                    Bank selectedAccount = null;
                    for (int i = 0; i <= bankAccounts.length - 1; i++) {
                        boolean bool = bankAccounts[i].matchesAccountNumber(selectedAccountNumber);
                        if (bool) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.println("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();
                    boolean deposited = selectedAccount.deposit(depositAmount);
                    if (deposited) {
                        System.out.println("Amount Deposited Successfully.");
                        System.out.println("Available Balance: " + selectedAccount.checkbalance());
                    } else {
                        System.out.println("Deposit Correct Amount of Money.");
                    }
                    break;
                case 3:
                    System.out.println("Enter the Account Number: ");
                    selectedAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int i = 0; i <= bankAccounts.length - 1; i++) {
                        boolean bool = bankAccounts[i].matchesAccountNumber(selectedAccountNumber);
                        if (bool) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.println("Enter Withdraw Amount: ");
                    double withdrawAmount = sc.nextDouble();
                    boolean withdrawn = selectedAccount.withdraw(withdrawAmount);
                    if (withdrawn) {
                        System.out.println("Amount Withdrawn Successfully.");
                        System.out.println("Available Balance: "+ selectedAccount.checkbalance());
                    } else {
                        System.out.println("Withdraw Correct Amount of Money.");
                    }
                    break;
                case 4:
                    System.out.println("Enter the Account Number: ");
                    selectedAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int i = 0; i <= bankAccounts.length - 1; i++) {
                        boolean bool = bankAccounts[i].matchesAccountNumber(selectedAccountNumber);
                        if (bool) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    double balanceAmount = selectedAccount.checkbalance();
                    System.out.println("Available Balance: " + balanceAmount);
                    break;

                case 5:
                    System.out.println("Enter the Account Number: ");
                    selectedAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int i = 0; i <= bankAccounts.length - 1; i++) {
                        boolean bool = bankAccounts[i].matchesAccountNumber(selectedAccountNumber);
                        if (bool) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    String account = selectedAccount.createAccountSummary();
                    System.out.println("Account Summary:\n" + account);
                    break;

                case 6:
                    System.out.println("Enter the Account Number: ");
                    selectedAccountNumber = sc.nextLong();
                    selectedAccount = null;
                    for (int i = 0; i <= bankAccounts.length - 1; i++) {
                        boolean bool = bankAccounts[i].matchesAccountNumber(selectedAccountNumber);
                        if (bool) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }
                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.println("Enter Minimum Balance: ");
                    double minimumBalance = sc.nextDouble();
                    boolean minimumBalanceStatus = selectedAccount.hasMinumumBalance(minimumBalance);
                    if (minimumBalanceStatus) {
                        System.out.println("Minimum Balance is maintained.");
                    } else {
                        System.out.println(
                                "Minimum Balance is not maintained."
                        );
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
