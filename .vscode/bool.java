import java.util.Scanner;
class bool{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
boolean f=true;
for(int i=2; i<=n-1; i++){
    if(n%i==0){
        f=false;
    break;
    
    }
}
if(f==true)
System.out.print("Prime");
        else{
            System.out.print("Not Prime");
    }
}
}
