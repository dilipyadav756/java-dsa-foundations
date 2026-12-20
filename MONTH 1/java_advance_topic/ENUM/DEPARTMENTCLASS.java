package ENUM;

import java.sql.SQLOutput;
import java.util.Scanner;

public class DEPARTMENTCLASS {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the name of the department class");
        String name =in.nextLine();

        DEpARTMENT d = DEpARTMENT.valueOf(name);
        System.out.println("SELECTED DEPARTMENT "+d);
    }
}
