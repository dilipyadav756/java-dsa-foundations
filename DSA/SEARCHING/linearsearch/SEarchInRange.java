package linearsearch;

public class SEarchInRange {
    public static void main(String[] args) {
      int nums [] ={3,4,55,63,12,13,14,15,16,17,18,19};
      int target = 12;
      int start =1;
      int end = 4;

      int ans = searchinRange(nums,target,start,end);
        System.out.println(ans);
    }

static int searchinRange(int[] nums, int target, int start, int end) {
    if (nums.length == 0){
        return -1;
    }
    for (int i = start; i <= end; i++) {
        if (nums[i] == target) {
            return i;

        }
    }
    return -1;
}}