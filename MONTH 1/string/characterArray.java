public class characterArray {
    static void main(String[] args) {
        String s = "JAVA";
//string to array
        char[] arr = s.toCharArray();

        System.out.println(arr[0]); // J
        System.out.println(arr[1]); // A
        System.out.println(arr[2]); // V
        System.out.println(arr[3]); // A
       // array to string
        char [] array = {'j','a','v','a'};
        String s1 = new String(array);
        for (int i = 0; i < s1.length(); i++) {
            System.out.print(s1.charAt(i));
        }

    }
}
