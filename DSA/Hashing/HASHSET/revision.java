package HASHSET;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class revision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<Integer>();
        int n = sc.nextInt();
       for(int i =0 ; i< n; i++){
           set.add(sc.nextInt());
       }
        System.out.println("size "+set.size());

        if (set.contains(sc.nextInt())) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
        int num = sc.nextInt();
        set.remove(num);

              for (int t : set) {
                  System.out.println(t);
      }
        System.out.println(set.isEmpty());

//Iterator<Integer> itr = set.iterator();
//    while (itr.hasNext()){
//        System.out.println(itr.next());
//    }
//       // 4. HashSet to Array Conversion (Most Important)
        Integer[] arr = set.toArray(new Integer[set.size()]);
        System.out.println(Arrays.toString(arr));
}}
