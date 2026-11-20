package Week_3;

import java.util.Scanner;

public class Valid_Palindrome {
    static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a String : ");
            String s = sc.nextLine();
             System.out.println(isPalindrome(s));
    }

    public static boolean isPalindrome(String s){
        int start = 0;
        int end = s.length()-1;

        while(start < end){

            while(start < end && !Character.isLetterOrDigit(s.charAt(start))){
                start++;
            }
            while(start < end && !Character.isLetterOrDigit(s.charAt(end))){
                end--;
            }

            char startChar = s.charAt(start);
            char endChar = s.charAt(end);

            if(Character.toLowerCase(startChar) != Character.toLowerCase(endChar)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
