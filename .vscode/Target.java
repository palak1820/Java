
import java.util.Scanner;
public class Target {
    public static boolean binarySearch(int arr[],int target) {
        int lo=0, hi=arr.length-1;
        while(lo<=hi){
            int mid=(lo+hi)/2;
            if (arr[mid]==target)return true;
            else if (target<arr[mid])hi=mid-1;
            else lo=mid+1;
        }
        return false;
        }
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter size of array:");
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.next();
            }
            System.out.print("Enter target");
            int target=sc.nextInt();
            System.out.print(binarySearch(arr,target));
        }
    }
}
