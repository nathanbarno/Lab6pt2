import java.util.Scanner;
/**
 * BankAccountDemo demonstrates the BankAccount class functionality
 * with two modes: whole dollar and currency calculations
 * 
 * @author Nathan Barno
 * @version v1.0
 * @since 10/19/25
 */
public class BankAccountDemo {
    
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("Bank Account Calculator");
            System.out.println("======================");
            System.out.println("1. Whole Dollar Mode");
            System.out.println("2. Currency Mode");
            System.out.print("Enter your choice (1 or 2): ");
            choice = keyboard.nextInt();
            
            if (choice == 1) {
                useWholeDollarMode();
            } else if (choice == 2) {
                useCurrencyMode();
            } else {
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        } while (choice != 1 && choice != 2);
    }
    
    /**
     * useWholeDollarMode asks the user for the starting balance, the interest, and
     * the number of months to process. A BankAccount object is created with balance and interest rates as
     * args. A loop runs based on number of months to process. For each month deposits, withdraws,
     * and interest rate is calculated. After the loop processes, ending balance, total deposits,
     * total withdraws, and total interest is displayed.
     */
    public static void useWholeDollarMode() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is your starting balance: $");
        int balance = keyboard.nextInt();
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        System.out.println("===============================");
        
        BankAccount bankAccount = new BankAccount(balance, intRate);
        
        for (int i = 1; i <= counter; i++) {
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextInt());
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextInt());
            bankAccount.calcInterest();
        }
        
        System.out.printf("\nEnding balance: $%,.2f", bankAccount.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f", bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f", bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f", bankAccount.getInterest());
    }
    
    /**
     * useCurrencyMode asks the user for the starting balance, the interest, and
     * the number of months to process. A BankAccount object is created with balance and interest rates as
     * args. A loop runs based on number of months to process. For each month deposits, withdraws,
     * and interest rate is calculated. After the loop processes, ending balance, total deposits,
     * total withdraws, and total interest is displayed.
     */
    public static void useCurrencyMode() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is your starting balance: $");
        double balance = keyboard.nextDouble();
        System.out.print("What is your interest rate? (ie enter 4.4 for 4.4%): ");
        double intRate = keyboard.nextDouble();
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        System.out.println("===============================");
        
        BankAccount bankAccount = new BankAccount(balance, intRate);
        
        for (int i = 1; i <= counter; i++) {
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextDouble());
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextDouble());
            bankAccount.calcInterest();
        }
        
        System.out.printf("\nEnding balance: $%,.2f", bankAccount.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f", bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f", bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f", bankAccount.getInterest());
    }
}