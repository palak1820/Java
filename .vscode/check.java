import java.util.Scanner;
class check{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
boolean f = true;
for (int i =2; i<n; i++){
    if(n%i==0){
        System.out.println("Not prime");
        f = false;
        break;
    }
}
if(f==true){
    System.out.print("Prime");
}
}
}