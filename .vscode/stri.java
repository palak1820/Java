import java.util.*;
public class stri {
    public static void main(String[] args) {
        String s ="abcadcdadcd";
        HashMap<Character,Integer> map = new HashMap<>();

         for(int i = 0;i<s.length(); i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                int val = map.get(ch);
                map.put(ch,  ++val);
            }else{
                map.put(ch,1);
            }
            }
            
            System.out.println(map);
        }
    }
        
