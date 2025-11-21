import java.util.Scanner;
public class MainBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Create Savings Account ===");
        System.out.print("Enter account Number: ");
        int saAccNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String sName = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double sBalance = sc.nextDouble();

        SavingsAccount sa = new SavingsAccount(saAccNo, sName, sBalance);
        System.out.print("\nEnter amount to deposit in Savings: ");
        double sDep = sc.nextDouble();
        sa.deposit(sDep);
        System.out.print("Enter amount to withdraw from Savings: ");
        double saWith = sc.nextDouble();
        sa.withdraw(saWith);

        System.out.println("\n=== Create Current Account ===");
        System.out.print("Enter Account Number: ");
        int cAccNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String cName = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double cBalance = sc.nextDouble();

        CurrentAccount ca = new CurrentAccount(cAccNo, cName, cBalance);
        System.out.print("\nEnter amount to deposit in Current: ");
        double cDep = sc.nextDouble();
        ca.deposit(cDep);
        System.out.print("Enter amount to withdraw from Current: ");
        double cWith = sc.nextDouble();
        ca.withdraw(cWith);

        System.out.println("\n--- Final Balances ---");
        System.out.println("Savings Account Balance: " + sa.getBalance());
        System.out.println("Current Account Balance: " + ca.getBalance());

        sc.close();
    }
}
