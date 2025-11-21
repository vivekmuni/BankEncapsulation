public class CurrentAccount extends Bank {

    public CurrentAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }
    @Override
    public void deposit(double amount) {
        System.out.println("\n--- Current Account Deposit ---");
        super.deposit(amount);
    }
    @Override
    public void withdraw(double amount) {
        System.out.println("\n--- Current Account Withdraw ---");
        double overdraftLimit = 5000;
        if (amount <= getBalance() + overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: " + amount);
            System.out.println(" Balance: " + getBalance());
        } else {
            System.out.println("Withdrawal unsuccessful! Overdraft limit exceeded.");
        }
    }
}
