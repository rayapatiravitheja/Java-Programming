/* Write a Java program to create a class called "Bank" with a collection of accounts and method to deposit and withdraw money. Also define a class called "Account" to maintain account details of a particular customer.

Input Format

First Input Corresponds to Account Holder Name
Second input Corresponds to Account Number
Third Input Corresponds to Account Branch
Fourth input Corresponds to Enter the Bank process either Withdraw or Deposit
Fifth input Corresponds to Enter the Bank Account either Major or Minor,If its Minor Account Enter the Guardian Name otherwise go to Next process.
Sixth input Corresponds to Either its a Current or Saving Account.
Seventh input Corresponds to old Bank Balance.
Eighth input Corresponds to Amount for Deposit or WithDraw.
Constraints

WithDraw limit only 10000

Output Format

Execute the Customer Details and Bank Balance Details.The Customer wants to Withdraw the Money,if its below than the Bank balance Execute the statement "Dear Customer,You not have a sufficient Amount in Your Account" and if its not in the limit Execute the statement "Dear Customer,Please Enter your Limited Withdraw Amount"

Sample Input 0

Varshini
78784455120
Erode
Deposit
Major
Current
45000
23700
Sample Output 0

Dear Customer,Here Your Account and Bank Details!!!
Account Holder Name:Varshini
Account Number:78784455120
Bank Branch:Erode
Amount Process:Deposit
Account Holder Major or Minor:Major
Account Type:Current
Old Bank Balance:45000.00
Current Bank Balance:68700.00
Sample Input 1

Venkatesh
78784455021
Coimbatore
Withdraw
Minor
Hari
Savings
51000
7000
Sample Output 1

Dear Customer,Here Your Account and Bank Details!!!
Account Holder Name:Venkatesh
Account Number:78784455021
Bank Branch:Coimbatore
Amount Process:Withdraw
Account Holder Major or Minor:Minor
Guardian Name:Hari
Account Type:Savings
Old Bank Balance:51000.00
Current Bank Balance:44000.00
Sample Input 2

Varshini
78784455120
Erode
Withdraw
Major
Current
45000
50000
Sample Output 2

Dear Customer,You not have a sufficient Amount in Your Account.
Sample Input 3

Swetha
78881455120
Coimbatore
Deposit
Minor
Senthil
Savings
54000
45000
Sample Output 3

Dear Customer,Here Your Account and Bank Details!!!
Account Holder Name:Swetha
Account Number:78881455120
Bank Branch:Coimbatore
Amount Process:Deposit
Account Holder Major or Minor:Minor
Guardian Name:Senthil
Account Type:Savings
Old Bank Balance:54000.00
Current Bank Balance:99000.00
 */

//Code

package Oops;
import java.util.*;

class Account {
    String holderName;
    String accountNumber;
    String branch;
    String process;
    String accountStatus;
    String guardianName;
    String accountType;
    double balance;

    Account(String holderName, String accountNumber, String branch,
            String process, String accountStatus, String guardianName,
            String accountType, double balance) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.branch = branch;
        this.process = process;
        this.accountStatus = accountStatus;
        this.guardianName = guardianName;
        this.accountType = accountType;
        this.balance = balance;
    }
}

class Bank {

    void deposit(Account acc, double amount) {
        double oldBalance = acc.balance;
        acc.balance += amount;
        printDetails(acc, oldBalance);
    }

    void withdraw(Account acc, double amount) {

        // Check insufficient balance first
        if (amount > acc.balance) {
            System.out.println("Dear Customer,You not have a sufficient Amount in Your Account.");
            return;
        }

        // Then check withdrawal limit
        if (amount > 10000) {
            System.out.println("Dear Customer,Please Enter your Limited Withdraw Amount");
            return;
        }

        double oldBalance = acc.balance;
        acc.balance -= amount;
        printDetails(acc, oldBalance);
    }

    void printDetails(Account acc, double oldBalance) {
        System.out.println("Dear Customer,Here Your Account and Bank Details!!!");
        System.out.println("Account Holder Name:" + acc.holderName);
        System.out.println("Account Number:" + acc.accountNumber);
        System.out.println("Bank Branch:" + acc.branch);
        System.out.println("Amount Process:" + acc.process);
        System.out.println("Account Holder Major or Minor:" + acc.accountStatus);

        if (acc.accountStatus.equalsIgnoreCase("Minor")) {
            System.out.println("Guardian Name:" + acc.guardianName);
        }

        System.out.println("Account Type:" + acc.accountType);
        System.out.printf("Old Bank Balance:%.2f%n", oldBalance);
        System.out.printf("Current Bank Balance:%.2f%n", acc.balance);
    }
}

public class Solution2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String holderName = sc.nextLine();
        String accountNumber = sc.nextLine();
        String branch = sc.nextLine();
        String process = sc.nextLine();
        String accountStatus = sc.nextLine();

        String guardianName = "";
        String accountType;

        if (accountStatus.equalsIgnoreCase("Minor")) {
            guardianName = sc.nextLine();
            accountType = sc.nextLine();
        } else {
            accountType = sc.nextLine();
        }

        double balance = sc.nextDouble();
        double amount = sc.nextDouble();

        Account account = new Account(
                holderName,
                accountNumber,
                branch,
                process,
                accountStatus,
                guardianName,
                accountType,
                balance);

        Bank bank = new Bank();

        if (process.equalsIgnoreCase("Deposit")) {
            bank.deposit(account, amount);
        } else if (process.equalsIgnoreCase("Withdraw")) {
            bank.withdraw(account, amount);
        }

        sc.close();
    }
}
