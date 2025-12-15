import java.util.Scanner;
class Enroll{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
int m=sc. nextInt();
int k=sc. nextInt();
int rem=m-k;
if(n<=rem){
System.out.print("yes");
}
else{
System.out.print("no");
}
}
}

