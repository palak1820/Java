import java.util.Scanner;
class Seven{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int sum=0;
int n=sc.nextInt();
int i=1;
while(i<=n){
    if(i%7==0){
    System.out.println(i);
    }
    i++;
}
}
}
