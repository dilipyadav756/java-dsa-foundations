package linearsearch;

public class Main {
    public static void main(String[] args) {
        int[] nums = {2323, 3432, 23, 3, 23, 44, 5, 3, 2, 4, 6, 7, 87, 53, 6, 4, 7, 4};
        int taget = 436;
        int ans = lineasearch(nums, taget);
        System.out.println(ans);

    }

    // search in the array : return the index if item found
    // otherwise if item is not found return -1;
    static int lineasearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        // run for loop
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];// check element at every index
            if (element == target) {
                return i;
            }
        }// this line will execues if none if the return statement above
        // hence return target not found '
        return -1;
    }
}

