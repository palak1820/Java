import java.util.Scanner;
class armstrong{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n =sc. nextInt();
int d=0,n1=n,n2=n;
while(n>0){
    d++;
    n=n/10;
}
int sum=0;
while(n1>0){
    int a = n1%10;
int p = 1;
for(int i=1; i<=d;i++){
    p=p*a;
}
sum=sum+p;
n1=n1/10;
}
if(sum==n2){
    System.out.print("Armstrong");
}
else{
    System.out.print("Not Armstrong");
}
}
}
