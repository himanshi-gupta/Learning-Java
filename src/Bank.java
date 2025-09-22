import java.util.*;

public class Bank {
    private final String name;
    private HashMap<UUID,Account> savingsAccounts;
    private HashMap<UUID,Account> currentAccounts;

    public Bank(String name){
        this.name = name;
        savingsAccounts = new HashMap<UUID, Account>();
        currentAccounts = new HashMap<UUID, Account>();
    }
    public void addSavingsAccount(UUID accNo, Account saveAcc){
        savingsAccounts.put(accNo, saveAcc);
    }

    public void addCurrentAccount(UUID accNo, Account currAcc){
        currentAccounts.put(accNo, currAcc);
    }

    public String getName() {
        return name;
    }

    protected HashMap<UUID, Account> getSavingAccounts(){
        return savingsAccounts;
    }

    protected HashMap<UUID, Account> getCurrentAccounts(){
        return currentAccounts;
    }
}
