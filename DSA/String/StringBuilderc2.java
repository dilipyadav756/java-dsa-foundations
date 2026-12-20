import java.util.ArrayList;

public class StringBuilderc2 {
    public static void main(String[] args) {
       StringBuilder sb = new StringBuilder("Java");
       sb.append(" DSA");
       System.out.println(sb.toString());
       StringBuilder sb2 = new StringBuilder("Java");
       sb2.append(" DSA");
       sb2.append(" DSA is easy when u study fully focoused");
        System.out.println(sb2.toString());

        StringBuilder sb8= new StringBuilder("Hello");

        sb8.append(" Java");

        //sb8.reverse();
        // reverse 2nd method
        int i =0 ;
        int j = sb8.length()-1;
        while(i<j){
            char temp = sb8.charAt(i);
            char temp2 = sb8.charAt(j);
            sb8.setCharAt(i,temp2);
            sb8.setCharAt(j,temp);
            i++;
            j--;
        }

        sb8.deleteCharAt(0);

        System.out.println(sb8);

       // string ko reverser karna hai best best method
        String name = "dilip yadav ";
        StringBuilder sb3 = new StringBuilder(name);
        sb3.reverse();
        System.out.println(sb3.toString());

    }
}
