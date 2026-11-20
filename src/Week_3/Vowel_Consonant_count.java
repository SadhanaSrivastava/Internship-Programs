package Week_3;

import java.util.Locale;
import java.util.Scanner;

public class Vowel_Consonant_count {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String s = sc.nextLine();
        int vowels = 0;
        int consonants = 0;
         for (int i = 0; i < s.length(); i++){
             char ch = Character.toLowerCase(s.charAt(i));
             if(ch >= 'a' && ch <= 'z'){
                 if(ch == 'a'|| ch == 'e'|| ch == 'i'|| ch == 'o'|| ch == 'u') {
                     vowels++;
                 }
                 else
                     consonants++;
             }
         }
        System.out.println("Vowels count is : "+ vowels);
        System.out.println("Consonants count is : "+ consonants);
    }
}
