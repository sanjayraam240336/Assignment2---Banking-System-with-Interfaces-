package Banking;
//Interface
interface BankAccount {
 void deposit(double amount);
 void withdraw(double amount);
 double getBalance();
}

//Savings Account
class SavingsAccount implements BankAccount {
 private double balance;
 private final double interestRate = 0.05;

 public SavingsAccount(double initialBalance) {
     this.balance = initialBalance;
 }

 public void deposit(double amount) {
     balance += amount;
     balance += balance * interestRate; // Add interest
     System.out.println("Deposited into Savings. Balance + Interest applied.");
 }

 public void withdraw(double amount) {
     if (balance - amount >= 500) { // Minimum balance rule
         balance -= amount;
         System.out.println("Withdrawn from Savings.");
     } else {
         System.out.println("Insufficient balance in Savings.");
     }
 }

 public double getBalance() {
     return balance;
 }
}

//Current Account
class CurrentAccount implements BankAccount {
 private double balance;
 private final double overdraftLimit = 1000;

 public CurrentAccount(double initialBalance) {
     this.balance = initialBalance;
 }

 public void deposit(double amount) {
     balance += amount;
     System.out.println("Deposited into Current Account.");
 }

 public void withdraw(double amount) {
     if (balance + overdraftLimit >= amount) {
         balance -= amount;
         System.out.println("Withdrawn from Current Account.");
     } else {
         System.out.println("Overdraft limit exceeded.");
     }
 }

 public double getBalance() {
     return balance;
 }
}

//Loan Account
class LoanAccount implements BankAccount {
 private double loanAmount;

 public LoanAccount(double loanAmount) {
     this.loanAmount = loanAmount;
 }

 public void deposit(double amount) {
     loanAmount -= amount; // Repayment
     System.out.println("Loan repayment made.");
 }

 public void withdraw(double amount) {
     System.out.println("Withdrawals not allowed in Loan Account.");
 }

 public double getBalance() {
     return loanAmount;
 }
}

//Main Class
public class BankingSystem {
 public static void main(String[] args) {
     BankAccount savings = new SavingsAccount(2000);
     BankAccount current = new CurrentAccount(1000);
     BankAccount loan = new LoanAccount(5000);

     System.out.println("\n--- Savings Account ---");
     savings.deposit(1000);
     savings.withdraw(800);
     System.out.println("Savings Balance: " + savings.getBalance());

     System.out.println("\n--- Current Account ---");
     current.deposit(500);
     current.withdraw(2000);
     System.out.println("Current Balance: " + current.getBalance());

     System.out.println("\n--- Loan Account ---");
     loan.deposit(1000); // Repayment
     loan.withdraw(500); // Not allowed
     System.out.println("Remaining Loan: " + loan.getBalance());
 }
}



