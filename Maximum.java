import java.util.Scanner;
class Minimum{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.print("Enter 1st number:");
int a=sc.nextInt();
System.out.print("Enter 2nd number:");
int b=sc.nextInt();
System.out.print("Enter 3rd number:");
int c=sc.nextInt();
if(a<b && a<c){
System.out.println("Minimum: "+a);
}
if(b<a && b<c){
System.out.println("Minimum: "+b);
}
if(c<a && c<b){
System.out.println("Minimum: "+c);
}
}
}










