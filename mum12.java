import java.util.Scanner;
class mum12{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.print("Enter 1st number:");
int a=sc.nextInt();
System.out.print("Enter 2nd number:");
int b=sc.nextInt();
System.out.print("Enter 3rd number:");
int c=sc.nextInt();
if (a<b){
if(a<c){
System.out.print(a);
}
else{
System.out.print(c);
}
}
else{
if(b<c){
System.out.print(b);
}
else{
System.out.print(c);
}
}}
}

