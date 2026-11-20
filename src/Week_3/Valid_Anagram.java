package Week_3;

import java.util.Scanner;

public class Valid_Anagram {
    static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the first String : ");
            String s1 = sc.next();
            System.out.println("Enter the Second String : ");
            String s2 = sc.next();
            System.out.println(isAnagram(s1,s2));
    }

    public static boolean isAnagram(String s1, String s2){
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        while(true){
            if(s1.length() != s2.length())
                return false;
            if(s1.length() == 0 && s2.length() == 0)
                return true;

            char ch = s1.charAt(0);
            s1 = s1.replace(ch + "", "");
            s2 = s2.replace(ch + "", "");

        }
    }
}
