
import java.util.Arrays;
import java.util.Scanner;

public class getMaxoccuringchar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int n = s.length();

//        if (n == 0) {
//            System.out.println("String is empty");
//            return;
//        }
//
//        char[] arr = str.toCharArray();
//
//        Arrays.sort(arr);
//
//        int maxfreq = 0;
//        char ans = arr[0];
//
//        int i = 0;
//
//        while (i < n) {
//
//            int j = i;
//
//            while (j < n && arr[i] == arr[j]) {
//                j++;
//            }
//
//            int freq = j - i;
//
//            if (freq > maxfreq) {
//                maxfreq = freq;
//                ans = arr[i];
//            }
//
//            i = j;
//        }
//
//        System.out.println("Maximum occurring character: " + ans);
//        System.out.println("Frequency: " + maxfreq);
//
//        sc.close();



        //method 2

        int [] freq = new int[26];
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }
        int maxfreq =0;
        char ans = s.charAt(0);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxfreq) {
                maxfreq = freq[i];
                ans = (char) (i+ 97);

            }
        }
        System.out.println(maxfreq);
        System.out.println(ans);

    }
}
