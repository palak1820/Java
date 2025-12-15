import java.util.Scanner;
class Divis{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n%5==0){
if(n%7==0){
System.out.println("Divisible by 5,7");
}
else{
System.out.println("Divisible by 5,");
}
}
else{
if(n%7==0){
System.out.println("Divisible by 7");
}
else{
System.out.println("not Divisible");
}
}
}

}




