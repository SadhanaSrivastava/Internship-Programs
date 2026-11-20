package Week_3;

import java.util.Scanner;

public class Palindrome_String {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String s = sc.next();

        if (isPalindrome(s))
            System.out.println(s + " is Palindrome");
        else
            System.out.println(s + " is not palindrome");
    }

    public static boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}
