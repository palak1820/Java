import java.util.Scanner;
class smallno{
    public static int smallest(int a,int b,int c){
        if(a<b&&a<c) return a;
        else if(b<a&&b<c) return b;
        else return c;
    
    }
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n1=sc.nextInt();
int n2=sc.nextInt();
int n3=sc.nextInt();
   System.out.println(smallest(n1,n2,n3));
}
}
