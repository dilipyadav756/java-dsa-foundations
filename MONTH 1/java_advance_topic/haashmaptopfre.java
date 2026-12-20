import java.util.HashMap;
import java.util.Scanner;

public class haashmaptopfre {
    public static void main(String args[]){
        String s = "bannana";
        HashMap<Character,Integer> map = new HashMap<Character,Integer>();
        for (int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

        }
        System.out.println(map);
    }
}
