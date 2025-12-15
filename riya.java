import java.util.Scanner;

void deposite(int amount){
	balance=balance+amount;
}
int checkBalance(){
	return Balance;
}
}
class Bank{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter initial amount:");
		int a=sc.nextInt();
		Account a1=new Account(a);
		while(true){
			System.out.println();
			System.out.println("Enter your initial amount:");
			int a=sc.nextInt();
			Account a1=new Account(a);
			while(true){ 
				System.out.println("Enter1.for deposite\nEnter2for withdraw\nEnter3 for check balance");
				int option=sc.nextInt();

			}


		}
	}
}