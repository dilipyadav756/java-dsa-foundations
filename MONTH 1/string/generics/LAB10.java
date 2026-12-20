package generics;

import java.util.Scanner;

public class LAB10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("eneter mark of sub1");
        String sub1 =sc.nextLine();
        System.out.println("eneter mark of sub2");
        String sub2 =sc.nextLine();
        System.out.println("eneter mark of sub3");
        String sub3 =sc.nextLine();

        Integer marks1 = Integer.valueOf(sub1);//string into Integer object
        Integer marks2 = Integer.valueOf(sub2);
        Integer marks3 = Integer.valueOf(sub3);
        int total   = marks1 + marks2+marks3;
        Integer totalmarks = total;
        System.out.println("Total marks "+totalmarks);
        double avg = totalmarks/3.0;
        System.out.println("Average marks "+avg);

    }
}
