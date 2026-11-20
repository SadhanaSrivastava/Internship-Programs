package Week_3;

import java.util.Scanner;

public class CheckString_Rotation {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string :");
        String s1 = sc.next();
        System.out.println("Enter Second string :");
        String s2 = sc.next();
        System.out.println(areRotations(s1,s2));
    }

    public static boolean areRotations(String s1, String s2) {

        if(s1.length() != s2.length())
            return false;
        if(s1.length() == 0)
            return true;

        String temp = s1+s1;

        if(temp.contains(s2)){
            return true;
        }
        return false;
    }
}
