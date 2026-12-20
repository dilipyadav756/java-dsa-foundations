package HASHSET;

import java.util.*;

public class Union {

    public static void main(String[] args) {

        int[] num1 = {1, 2, 3, 4, 5};
        int[] num2 = {3, 4, 5, 6, 7};

        int[] t = union(num1, num2);

        System.out.println(Arrays.toString(t));
    }

    public static int[] union(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();

        for (int a : nums1) {
            set.add(a);
        }

        for (int b : nums2) {
            set.add(b);
        }

        int[] ans = new int[set.size()];
        int i = 0;

        for (int c : set) {
            ans[i] = c;
            i++;
        }

        return ans;
    }
}