import java.util.Scanner;
class oddno{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();//2386
while(n>0){
    int d=n%10;
    if(d%2==1){
        System.out.println(d);
    }
    n = n/10;
}
}
}