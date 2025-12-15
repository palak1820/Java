import java.util.*;
public class hash {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,6,9};
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i =0;i<arr.length; i++){
        map.put(i, arr[i]);
    }
    System.out.println(map);
    System.out.println(map.size());
    System.out.println(map.get(5));
    System.out.println(map.containsKey(8));
    System.out.println(map.containsKey(5));
}
}
