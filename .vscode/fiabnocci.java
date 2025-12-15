
import java.util.*;
public class fiabnocci {
    int ft=0, st=1;
    public static void fib(int n){
        if (n == 0){ 
        System.out.println(n+" "); 
            return;
    }
 int tt=ft+st;
 System.out.println(ft+" ");
 ft=st;
 st=tt;
 fib(n-1);
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number: ");
    int a=sc.nextInt();
    fib(a);
}
}
