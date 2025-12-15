import java.util.Scanner;
class prime{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
for(int i=2; i<=n-1; i++){
    boolean f=true;
for(int j=2;j<i;j++){
    if(i%j==0){
        f=false;
    break;
    }
}
if(f)
System.out.println(i);
        
    }
}
}
