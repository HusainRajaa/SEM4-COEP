// Write a Java program to create a class named BankAccount that:
// Has instance variables for accountHolderName (String), balance (double), and a
// static variable bankName (String).Contains methods to perform operations like:
// i. ii. Deposit an amount (add to balance).
// Withdraw an amount (deduct from balance if sufficient funds are
// available).
// iii. Display account details.
// iv. v. Includes a static method to set the bankName for all accounts.
// Demonstrates the use of relational operators (e.g., <, <=, >), logical
// operators (&&, ||), and the ternary operator in methods.
// vi. In the main() method, create multiple BankAccount objects, perform
// deposit/withdraw operations, and print the account details.


import java.util.*;
class BankAccount {
    private String accountHolderName;
    private double balance;
    static String bankName;
    private String password;

    BankAccount(String name, double bal, String pass){
        this.accountHolderName = name;
        this.balance = bal;
        this.password = pass;
    }

    void deposit(){
        System.out.println("Enter the amt to deposit ");
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        
        if(amount > 0)
        this.balance += amount;

    }
    void withdraw(){
        System.out.println("Enter the amt to withdraw and password");
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        sc.nextLine();
        String pass = sc.nextLine();


        if(password.equals(pass) && amount <= this.balance){
            
                balance = balance - amount;
            
        }

        else if(amount > this.balance){
            System.out.println("You dont have Enough Balance");
        }

        else if(!password.equals(pass)){
            System.out.println("Incorrect Password");
        }



    }
    void display(){
        System.out.println(" Account Holder Name : "+ this.accountHolderName + " Balance = " + this.balance + " Bank Name = " + bankName);
    

    }
    static void setBankName(){
        System.out.println("Enter the bank name : ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        bankName = name;
    }


}

class assignment4{
    public static void main(){
        BankAccount.setBankName();
        BankAccount B1 = new BankAccount("Husain",1000,"1234");
        BankAccount B2 = new BankAccount("Joy", 1000000, "7890");
        System.out.println("Husain's Details : ");
        B1.display();
        B1.deposit();
        B1.display();
        B1.withdraw();
        B1.display();

        System.out.println("Joy's Details : ");

        B2.display();
        B2.deposit();
        B2.display();
        B2.withdraw();
        B2.display();


    }
}