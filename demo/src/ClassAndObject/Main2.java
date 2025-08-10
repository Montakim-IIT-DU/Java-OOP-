package ClassAndObject;

public class Main2 {
       public static void main(String[] args) {
           BankAccount acc1 = new BankAccount();
           acc1.AccountHolder = "Montakim";
           acc1.AccountNumber = "12345";
           acc1.balance =5990;

           acc1.deposit(1200);
           acc1.withdraw(200);
           acc1.ShowBalance();
       }

}