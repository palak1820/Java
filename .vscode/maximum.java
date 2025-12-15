import java.util.Scanner;
class maximum{
public static int maximum (int a,int b, int c){
    if(a>b&&a>c) return a;
    if(b>a&&b>c) return b;
    if(c>a&&c>b) return c;
    return a;
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int a=sc. nextInt();
int b=sc. nextInt();
int c=sc. nextInt();
int n=maximum(a,b,c);
System.out.println("maximum: "+n);
}
}
