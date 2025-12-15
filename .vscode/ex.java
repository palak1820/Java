import java.util.Scanner;
class ex{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc. nextInt();
int p=1;
for(int i=1;i<=2*n;i++){
    for(int j=1;j<=2*n-1;j++){
        if(i==j||i+j==2*n)
    System.out.print(p);
    else 
System.out.print(" ");
}
if(i<n) p++;
else p--;
System.out.println();
}
}
}