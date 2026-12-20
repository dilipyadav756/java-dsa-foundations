package Binarysearch;

public class Binarysearch {
    public static void main(String[] args) {
 int [] array  = {1,2,3,4,5,6,7,8,90,123,14141};
 int target = 123;
 int ans = binarySearch(array,target);
        System.out.println(ans);

    }
    public static int binarySearch(int[] array, int target) {
        int start = 0;
        int end  = array.length - 1;

        // it may give error if length of array is larger
   while (start <= end) {
       int mid = start +( end - start)/2;
 if ( target < array[mid]) {
     end = mid - 1;
 } else if (target > array[mid]) {
     start = mid + 1;
 }
else  {
    return mid;
 }}
return -1;
    }
}
