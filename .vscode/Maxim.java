
public class Maxim {

    public static void main(String args[]){
        int []arr={3,9,7};
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
System.out.print(max);
    }  
}
