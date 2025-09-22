public class SavingsAccount  extends Account{

    public SavingsAccount(int balance, String fullname) {
        super(balance, fullname);
    }

    @Override
    public void withdrawMoney(int amount){
        int bal = getBalance();
        if(bal<amount) {
            System.out.println("Insufficient Balance!");
            return;
        }
        setBalance(bal-amount);
        System.out.println("Amount - "+ amount + " successfully subtracted");
    }
}
