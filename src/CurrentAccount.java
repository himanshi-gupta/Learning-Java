public class CurrentAccount extends Account {

    private int limit = 50000;

    public CurrentAccount(int balance, String fullname){
        super(balance, fullname);
    }


    @Override
    public void withdrawMoney(int amount) {
        int bal = getBalance();
        if(amount>bal+limit){
            System.out.println("Insufficient Balance!");
            return;
        }
        else if(amount>bal){
            limit -= amount - bal;
            System.out.println("Amount - "+ amount + " successfully subtracted");
            System.out.println("You have a left overdraft limit of " + limit);
            return;
        }
        setBalance(bal - amount);
        System.out.println("Amount - "+ amount + " successfully subtracted");
    }
}
