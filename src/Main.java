import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static Account getAccNo(Bank hdfcBank){
        System.out.println("Enter the account no - ");
        Scanner scanner = new Scanner(System.in);
        String accInput = scanner.next();
        UUID  accNo = UUID.fromString(accInput);
        System.out.println("Types of Account - ");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice for Account type - ");
        int accType = scanner.nextInt();
        if(accType == 1 && hdfcBank.getSavingAccounts().containsKey(accNo)){
            return hdfcBank.getSavingAccounts().get(accNo);
        }
        else if(accType == 2 && hdfcBank.getCurrentAccounts().containsKey(accNo)){
            return hdfcBank.getCurrentAccounts().get(accNo);
        }
        else {
            System.out.println("No account with this account Number!");
            return null;
        }
    }

    public static void main(String[] arg){
        Bank hdfcBank = new Bank("HDFC");
        int choice;
        Account acc = null;
        int initialAmount;
        int accType;
        String fullname;
        Scanner scanner = new Scanner(System.in);
        do{
            System.out.println("----- Welcome to HDFC Bank -----");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.print("\nEnter Choice - ");
            choice = scanner.nextInt();
            switch (choice){
                case 1: {
                    System.out.println("Types of Account - ");
                    System.out.println("1. Savings Account");
                    System.out.println("2. Current Account");
                    System.out.print("Enter choice for Account type - ");
                    accType = scanner.nextInt();
                    System.out.print("Enter Name - ");
                    fullname = scanner.next();
                    System.out.print("Enter amount to deposit - ");
                    initialAmount = scanner.nextInt();

                    if (accType == 1) {
                        acc = new SavingsAccount(initialAmount, fullname);
                        UUID accNo = acc.getAccNo();
                        hdfcBank.addSavingsAccount(accNo, acc);
                        acc.displayAccountDetails(accNo);
                    }
                    else if (accType == 2) {
                        acc = new CurrentAccount(initialAmount, fullname);
                        UUID accNo = acc.getAccNo();
                        hdfcBank.addCurrentAccount(accNo, acc);
                        acc.displayAccountDetails(accNo);
                    }
                    else
                        System.out.println("Invalid Input!");
                    break;
                }
                case 2: {
                    acc = getAccNo(hdfcBank);
                    if(acc!=null) {
                        System.out.print("Enter amount to deposit - ");
                        initialAmount = scanner.nextInt();
                        acc.depositMoney(initialAmount);
                    }
                    break;
                }
                case 3:{
                    acc = getAccNo(hdfcBank);
                    if(acc!=null) {
                        System.out.print("Enter amount to withdraw - ");
                        initialAmount = scanner.nextInt();
                        acc.withdrawMoney(initialAmount);
                    }
                    break;
                }
                case 4:{
                    acc = getAccNo(hdfcBank);
                    if (acc != null)
                        acc.checkBalance();
                    break;
                }
                default:{
                    System.out.println("No valid Input!");
                    break;
                }
            }
        }while (choice>=1 && choice<=4);
    }


}
