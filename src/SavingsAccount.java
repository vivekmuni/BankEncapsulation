public class SavingsAccount extends Bank {

    public SavingsAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }
    @Override
    public void deposit(double amount) {
        System.out.println("\n--Savings Account Deposit--");
        super.deposit(amount);
    }
    @Override
    public void withdraw(double amount) {
        System.out.println("\n-- Savings Account Withdraw --");
        if (amount > getBalance()) {
            System.out.println("Withdrawal unsuccessful! there no  enough balance in  Account.");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: " + amount);
            System.out.println("Remaining Balance: " + getBalance());
        }
    }
}
