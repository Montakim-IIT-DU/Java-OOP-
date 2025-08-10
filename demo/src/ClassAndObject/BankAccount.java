package ClassAndObject;

import java.sql.SQLOutput;

public class BankAccount{
    String AccountHolder ;
    String AccountNumber;
    double balance;

    void deposit(double amount){
        balance += amount ;
        System.out.println("deposited " +amount);
    }
    void withdraw(double amount ){
        if(amount>balance){
            System.out.println("Insufficient balance" );
        }
        else{
            balance-=amount;
            System.out.println("Withdraw " + amount);
        }
    }
    void ShowBalance(){
        System.out.println("balance " + balance);
    }

}


