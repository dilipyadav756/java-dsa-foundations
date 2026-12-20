import java.util.Scanner;

public class countvowels3p {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        char arr [] = str.toCharArray();
        int count = 0;
        for (int i = 0; i < arr.length; i++){
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u'){
                count++;
            }
        }
        System.out.println(count);


    }
}
