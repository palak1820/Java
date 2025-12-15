
import java.util.Scanner;
public class Public{
    public static int first(int arr[],int target){
        int lo=0,hi=arr.length-1,ans=-1;
        while(lo<=hi){
            int mid=(lo+hi)/2;
            if(arr[mid]==target){
                ans=mid;
                hi=mid-1;
            }
            else if(target>arr[mid]){
                lo=mid+1;
            }
            else{
                hi=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter target:");
        int target=sc.nextInt();
        System.out.print(first(arr,target));
    }
}
