public class question1 {
    public static void main(String[] args) {
        String s ="HELLo";
        char [] arr = s.toCharArray();
     for (int i =0;i<arr.length;i++) {
         if (arr[i]=='L') {
             arr[i]='x';
         }
     }
     System.out.println(s);
     String s1 =new String(arr);
     System.out.println(s1);
    }
}
