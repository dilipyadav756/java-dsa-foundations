public class InterningNew {
    public static boolean equals(String str1,String str2){
        if (str1.length() != str2.length()) return false;
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) return false;

        }
        return true;
    }
    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "abc";
        String s = new String("abcsdfgv");
        String s1 = new String("abcsdffdgv");
        System.out.println(s.equals(s1));
        System.out.println(equals(str1,str2));
    }
}
