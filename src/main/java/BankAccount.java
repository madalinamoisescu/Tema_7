public class BankAccount {

    private String ownerName;
    private double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

// Metode:
    public void deposit(double amount) {
        this.balance = this.balance + amount;
    }

    public void withdraw(double amount) {
        if (this.balance < 0) {
            System.out.println("You cannot withdraw. Not enough funds.");
        } else {
            this.balance = this.balance - amount;
        }
    }

    public void displayBalance() {
        System.out.println("Balance: " + balance);
    }

}
