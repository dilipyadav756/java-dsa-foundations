package HASHSET;

import java.util.HashSet;

public class findUniqueElement {
    public static void main(String[] args) {
int [] arr = {1,2,2,3,3,4,5};
int ans = countunique(arr);
        System.out.println(ans);
    }
    public static int countunique(int [] arr){
        HashSet<Integer> set = new HashSet<>();
        for (int num :arr){
        set.add(num);
 }return set.size();


}}
