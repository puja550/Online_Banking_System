
import java.util.Scanner;

public class BankService {
    Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.print("Enter Account Holder Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        int accNo = Bank.accountCounter++;
        Account account = new Account(accNo, name, balance);
        Bank.accounts.put(accNo, account);

        System.out.println("Account Created Successfully!");
        System.out.println("Account Number: " + accNo);
    }

    public void deposit() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        Account acc = Bank.accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        acc.deposit(amount);
        Bank.transactions.add(new Transaction(accNo, "Deposit", amount));
        System.out.println("Deposit Successful!");
    }

    public void withdraw() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        Account acc = Bank.accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (acc.withdraw(amount)) {
            Bank.transactions.add(new Transaction(accNo, "Withdraw", amount));
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void transfer() {
        System.out.print("From Account: ");
        int fromAcc = sc.nextInt();
        System.out.print("To Account: ");
        int toAcc = sc.nextInt();
        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        Account sender = Bank.accounts.get(fromAcc);
        Account receiver = Bank.accounts.get(toAcc);

        if (sender == null || receiver == null) {
            System.out.println("Invalid Account Number!");
            return;
        }

        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            Bank.transactions.add(new Transaction(fromAcc, "Transfer Sent", amount));
            Bank.transactions.add(new Transaction(toAcc, "Transfer Received", amount));
            System.out.println("Transfer Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void checkBalance() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        Account acc = Bank.accounts.get(accNo);
        if (acc != null) {
            System.out.println("Account Holder: " + acc.getHolderName());
            System.out.println("Balance: ₹" + acc.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    public void showTransactions() {
        if (Bank.transactions.isEmpty()) {
            System.out.println("No transactions found!");
            return;
        }
        for (Transaction t : Bank.transactions) {
            System.out.println(t);
        }
    }
}
