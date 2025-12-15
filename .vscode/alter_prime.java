
    import java.util.Scanner;
    public class alter_prime {
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
for(int i=2; i<=n-1; i++){
    boolean f = true;
    for(int j =2; j<i; j++){
        if(i%j==0){
            f =false;
            break;
        }
    }
    if(f==true){
        if count%2==0){
            System.out.println(i);
            count++;
        }
    }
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


