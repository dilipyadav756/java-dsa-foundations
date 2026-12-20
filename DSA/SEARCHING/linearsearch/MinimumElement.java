package linearsearch;

public class MinimumElement {
    public static void main(String[] args) {
   int [] arr = {1,2,3,4,-15,6,-7,8,-9,10};
        System.out.println(MinimumElement(arr));
    }
    //aasume arr .length!= 0;
    static int MinimumElement(int[] arr) {
   int min = arr[0];
   int n = arr.length;
   for (int i =0;i<n;i++){
       if (arr[i]<min){
           min=arr[i];
       }
   }
   return min;
    }
}
