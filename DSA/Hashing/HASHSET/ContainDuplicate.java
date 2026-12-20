package HASHSET;

import java.util.HashSet;
import java.util.Scanner;

public class ContainDuplicate {
    public static void main(String args[]) {
        int[] nums = { 4, 3, 2};
        boolean ans = containDuplicate(nums);
        System.out.println(ans);
    }

    public static boolean containDuplicate(int[] nums) {
            HashSet<Integer> set = new HashSet<>();
            for (int num : nums) {
                if (set.contains(num)) {
                    return true;
                } else {
                    set.add(num);
                }

            }
            return false;
    }
}

