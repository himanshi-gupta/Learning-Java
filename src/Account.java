import java.util.UUID;

public abstract class Account {
    private final UUID accNo;
    private String name;
    private int balance;

    public Account(int amount, String fullname){
        accNo = UUID.randomUUID();
        name = fullname;
        balance = amount;
    }

    public void depositMoney(int amount){
        balance+=amount;
        System.out.println("Amount - "+ amount + " successfully added!");
    }

    protected abstract void withdrawMoney(int amount);

    protected void checkBalance(){
        System.out.println("Account Balance - " + balance);
    }

    protected void displayAccountDetails(UUID accNo){
        System.out.println("Account No - " + accNo);
        System.out.println("Name - " + name);
        System.out.println("balance - "+ balance);
    }

    protected UUID getAccNo(){
        return accNo;
    }

    protected String getName() {
        return name;
    }

    protected void setName(String fullname){
        name = fullname;
    }

    protected int getBalance(){
        return balance;
    }

    protected void setBalance(int amount){
        balance = amount;
    }
}
