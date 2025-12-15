import java.util.Scanner;
class count{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int d=0;
while(n>0){
     d++;
    n=n/10;
        System.out.print(d);
    }
    n = n/10;
}
}
