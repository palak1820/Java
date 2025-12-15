public class Account {
    int balance;
    void withdraw(int amount){
        balance=balance-amount;
    }
    void deposit(int amount){
        balance=balance+amount;
    }
int checkBalance(){
    return balance;
}
}
class Bank{
    public static void main(String[] args) {
        Account a1=new Account();
        a1.balance=5000;
        System.out.println(a1.checkBalance());
        a1.withdraw(500);
        System.out.println(a1.checkBalance());
        a1.withdraw(1000);
        System.out.println(a1.checkBalance());
    }
}  

