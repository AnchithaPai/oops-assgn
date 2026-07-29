import java.util.ArrayList;
import java.util.List;

interface Account {
    void deposit(double amount);

    void withdraw(double amount);

    double calculateInterest();

    double viewBalance();
}

class SavingsAccount implements Account {
    private double balance;
    private double interestRate;

    public SavingsAccount(double balance, double interestRate) {
        this.balance = balance;
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }

   @Override
    public double calculateInterest() {
        return balance * interestRate;
    }
    @Override
    public double viewBalance() {
        return balance;
    }

    // Unique method for SavingsAccount
    public void applyInterest() {
        balance += calculateInterest();
    }
}

class CurrentAccount implements Account {
    private double balance;

    public CurrentAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }
@Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    @Override
    public double calculateInterest() {
        // Current account doesn't earn interest
        return 0;
    }

    @Override
    public double viewBalance() {
        return balance;
    }
// Unique method for CurrentAccount
public void overdraft() {
    System.out.println("Overdraft facility activated.");
}
}

class Bank {
private List<Account> accounts;

public Bank() {
    this.accounts = new ArrayList<>();
}

public void addAccount(Account account) {
    accounts.add(account);
    System.out.println(account+":was added");
}

public List<Account> getAccounts() {
    return accounts;
}
}
public class jc26 {
public static void main(String[] args) {
    Bank bank = new Bank();

    // Creating SavingsAccount and CurrentAccount objects
    SavingsAccount savingsAccount = new SavingsAccount(5000, 0.05);
    CurrentAccount currentAccount = new CurrentAccount(10000);
// Adding accounts to the bank
bank.addAccount(savingsAccount);
bank.addAccount(currentAccount);

// Depositing and withdrawing from accounts
savingsAccount.deposit(2000);
currentAccount.withdraw(500);

// Viewing balances
System.out.println("Savings Account Balance: $" + savingsAccount.viewBalance());
System.out.println("Current Account Balance: $" + currentAccount.viewBalance());

// Applying interest and overdraft
if (savingsAccount instanceof SavingsAccount) {
    ((SavingsAccount) savingsAccount).applyInterest();
}
if (currentAccount instanceof CurrentAccount) {
    ((CurrentAccount) currentAccount).overdraft();
}

// Viewing balances after applying interest and overdraft
System.out.println("Savings Account Balance after interest: $" + savingsAccount.viewBalance());
System.out.println("Current Account Balance after overdraft: $" + currentAccount.viewBalance());
}
}
