/**
 * This class represents a BankAccount with balance, monthly interest rate,
 * and methods to track deposits, withdrawals, and interest calculations.
 * 
 * @author Nathan Barno
 * @version v1.0
 * @since 10/19/25
 */
public class BankAccount {
    
   
    private double balance;       
    private double deposit;        
    private double withdraw;       
    private double interest;      
    private double monthlyIntRate; 
    
    /**
     * No-arg constructor that sets monthlyIntRate to 0.044/12 and all others to 0
     */
    public BankAccount() {
        monthlyIntRate = 0.044 / 12; 
        balance = 0.0;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
    }
    
    /**
     * Constructor that accepts int balance and double interest rate
     * @param inBalance The starting balance as an integer
     * @param intRate The annual interest rate as a percentage
     */
    public BankAccount(int inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = (intRate / 100.0) / 12.0; 
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
    }
    
    /**
     * Constructor that accepts double balance and double interest rate
     * @param inBalance The starting balance as a double
     * @param intRate The annual interest rate as a percentage
     */
    public BankAccount(double inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = (intRate / 100.0) / 12.0; 
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
    }
    
    /**
     * Gets the current balance
     * @return The current balance
     */
    public double getBalance() {
        return balance;
    }
    
    /**
     * Gets the total deposits
     * @return The total amount deposited
     */
    public double getDeposit() {
        return deposit;
    }
    
    /**
     * Gets the total withdrawals
     * @return The total amount withdrawn
     */
    public double getWithdraw() {
        return withdraw;
    }
    
    /**
     * Gets the total interest earned
     * @return The total interest earned
     */
    public double getInterest() {
        return interest;
    }
    
    /**
     * Makes a deposit to the account (double version)
     * @param add The amount to deposit
     */
    public void makeDeposit(double add) {
        if (add > 0) {
            balance += add;
            deposit += add;
        }
    }
    
    /**
     * Makes a deposit to the account (int version)
     * @param add The amount to deposit
     */
    public void makeDeposit(int add) {
        if (add > 0) {
            balance += add;
            deposit += add;
        }
    }
    
    /**
     * Makes a withdrawal from the account (double version)
     * @param sub The amount to withdraw
     */
    public void makeWithdraw(double sub) {
        if (sub > 0 && sub <= balance) {
            balance -= sub;
            withdraw += sub;
        }
    }
    
    /**
     * Makes a withdrawal from the account (int version)
     * @param sub The amount to withdraw
     */
    public void makeWithdraw(int sub) {
        if (sub > 0 && sub <= balance) {
            balance -= sub;
            withdraw += sub;
        }
    }
    
    /**
     * Calculates and adds monthly interest to the account
     * Only calculates interest if balance is greater than 0
     */
    public void calcInterest() {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }
}