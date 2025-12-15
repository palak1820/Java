import java.util.*;
public class Merge_Sort{
    
    public static void marge(int[] arr, int st,int mid, int end){
        ArrayList<Integer> list = new ArrayList<>();
        int low = st;
        int high = mid + 1;
        while(low<= mid && high <= end){
            if(arr[low]<arr[high]){
                list.add(arr[low++]);
            }else{
                list.add(arr[high++]);
            }
        }
        while(low<= mid){
            list.add(arr[low++]);
        }
        while(high <= end){
            list.add(arr[high++]);
        }
        
        for(int i=st;i<=end;i++){
            arr[i] = list.get(i-st);
        }
        
    }
    
    
    
    public static void margeSort(int[] arr, int st, int end){
        if(st == end) return;
        int mid = (st + end) / 2;
        margeSort(arr, st, mid);
        margeSort(arr, mid+1, end);
        marge(arr, st, mid, end);
    }
    
    
    
  public static void main(String[] args) {
      int[] arr = {8,4,7,3,5,6,1,2};
      margeSort(arr, 0, arr.length-1);
      System.out.println(Arrays.toString(arr));
  }
}