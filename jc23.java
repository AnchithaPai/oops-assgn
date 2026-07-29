class BankAccount {
    protected double balance;
    public void deposit(double amount) {
      balance += amount;
    }
    public void withdraw(double amount) {
      balance -= amount;
    }
    public double getBalance() {
      return balance;
    }
  }
  class SavingsAccount extends BankAccount {
    private static final double WITHDRAWAL_LIMIT = 500;
    private static final double WITHDRAWAL_FEE = 5;
    @Override
    public void withdraw(double amount) {
      if (amount > WITHDRAWAL_LIMIT) {
        System.out.println("Withdrawal limit of " + WITHDRAWAL_LIMIT + " exceeded.");
        return;
      }
      balance -= WITHDRAWAL_FEE;
      super.withdraw(amount);
    }
  }
  class CheckingAccount extends BankAccount {
    private static final double WITHDRAWAL_FEE = 10;
    @Override
    public void withdraw(double amount) {
      balance -= WITHDRAWAL_FEE;
      super.withdraw(amount);
    }
  }
  public class jc23 {
    public static void main(String[] args) {
      System.out.println("Anchitha CSE-C 23256");
      SavingsAccount savingsAccount = new SavingsAccount();
      savingsAccount.deposit(1000);
      savingsAccount.withdraw(300);
      System.out.println("Savings Account Balance: " + savingsAccount.getBalance());
      CheckingAccount checkingAccount = new CheckingAccount();
      checkingAccount.deposit(1000);
      checkingAccount.withdraw(300);
      System.out.println("Checking Account Balance: " + checkingAccount.getBalance());
    }
  }
  
