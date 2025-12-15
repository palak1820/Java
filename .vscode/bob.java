import java.util.Scanner;
public class bob {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int [n];
    for (int i=0;i<n-1;i++){
        boolean f=false;
    }
    for(int i=0;i<n-1-i;j++){
        for(int j=0;j<n-1;j++){
            if(arr[j+1]<arr[j]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                f=true;
            }
        }
    }
    if(false==false)break;
        System.out.print(arr[i]+" ");
    }
    }

