package linearsearch;

public class EvenDigit {
    public static void main(String[] args) {
 int [] nums = {3,4,3,344,3,43,-34,34,2};
 int ans = EvenNoOFDigit(nums);
        System.out.println(ans);
    }
    public static int EvenNoOFDigit(int[] nums) {
        int count =0;
for (int num : nums) {
    if (even(num)){
        count++;
    }

        }
return count;
    }
    //count no of digit
    static int  digit(int num){
        int count = 0;
if (num<0){
    num=num*-1;
}
if (num == 0){
    return 1;
}
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }
    static boolean even(int num){
        int numberofdigits = digit(num);
        if (numberofdigits%2==0){
            return true;
        }
        return false;
    }
}
