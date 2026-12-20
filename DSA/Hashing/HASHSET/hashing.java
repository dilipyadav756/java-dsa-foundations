package HASHSET;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class hashing {
    public  static void main(String[] args) {
        // creation of set
        HashSet<Integer> set1 = new HashSet<>();
        // inserting a element in hash set
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);
        set1.add(4);// duplicate
        System.out.println(set1);
        //search - contain
        if (set1.contains(1)) {
            System.out.println("set 1 conatin 1 ");
        }
        if (!set1.contains(6)) {
            System.out.println("does not conatin");
        }

        HashSet<String> set2 = new HashSet<>();
        set2.add("apple");
        set2.add("orange");
        set2.add("pear");
        System.out.println(set2);
        System.out.println(set2.add("apple"));
        System.out.println(set2.contains("apple"));
        System.out.println(set2.remove("apple"));
        System.out.println(set2);
//        System.out.println(set2.clear());
//6. How to traverse a HashSet? ams hashset me index use nhi kar skte ha
//method 1 enhance for loop
//        for (int num :set1){
//            System.out.println(num);
//        }
//        System.out.println(set1.size());
//    }
        //method 2 : iterator
//        Iterator<Integer> itr = set1.iterator();
//
//        while (itr.hasNext()) {
//            System.out.println(itr.next());
//        }
        // method 3: Lambda expression
        set1.forEach(num -> System.out.println(num));
    }}

