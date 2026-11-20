package Week_3;

import java.util.Scanner;

public class FirstNonRepeating_Char {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String s = sc.nextLine();

        for(int i = 0; i < s.length(); i++) {
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j))
                    count++;
            }
            if (count == 1) {
                System.out.println("First non-repeating character is : "+ s.charAt(i));
                return;
            }
        }
        System.out.println("No non-repeating character is present");
    }
}
