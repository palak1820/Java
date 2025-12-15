import java.util.Scanner;

public class Account {
    int balance;
    Account(int amount){
        balance=balance=amount;
    }
    void withdraw(int amount){
        balance=balance-amount;
    }
    void deposite(int amount){
        balance=balance+amount;
    }
int checkBalance(){
    return balance;
}
}
class Bank{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter initial amount:");
        int a=sc.nextInt();
        int a1=new Account();
        Account a1=new Account(a);
        System.out.println(a1.checkBalance());
        a1.withdraw(500);
        System.out.println(a1.checkBalance());
        a1.withdraw(1000);
        System.out.println(a1.checkBalance());
    }
}  
