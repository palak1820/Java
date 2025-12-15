import java.util.Scanner;
class Divi{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n<=10){
System.out.println("no fine");
}
if(n>10&&n<=15){
System.out.println((n-10)*2);
 }
if(n>15&&n<=20){
System.out.println((n-15)*5+10);
}
if(n>20){
System.out.println("cancelled");
}
}
}





 

