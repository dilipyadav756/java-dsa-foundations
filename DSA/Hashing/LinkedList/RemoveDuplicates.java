package LinkedList;
import java.util.*;
import java.util.Arrays;
import java.util.LinkedList;

public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] nums) {
        HashSet<Integer> list = new HashSet<Integer>();
        for(int t : nums){

            }
        int[] ans = new int[list.size()];
        int i = 0;

        for (int num : list) {
            ans[i] = num;
            i++;
        }


    return ans ;
    }


    public static void main(String[] args) {
        int [] nums = {1,1,1,1,1,1};
        System.out.println(Arrays.toString(removeDuplicates(nums)));
    }
}
