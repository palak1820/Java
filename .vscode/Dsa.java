
import java.util.Scanner;
public class Dsa {
    public static void main (String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter "+i+" index value:");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            int a=arr[i];
            int sum=0;
            while(a>0){
                int d=a%10;
                sum=sum+d;
                a=a/10;
            }
            System.out.print(sum+" ");
        }
    }
}
