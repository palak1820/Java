import java.util.Scanner;
class even{
public static void oddEven(int n){
    int odd=0,even=0;
    while(n>0){
        int a=n%10;
        if(a%2==0) even++;
        else odd++;
        n=n/10;
    }
    System.out.print("Odd digits: "+odd+"\n Even digits: "+even);
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
oddEven(n);
}
}
