package Week_3;

import java.util.Scanner;

public class Reverse_Word {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String s = sc.nextLine();

        System.out.println("The Reversed String is : \n"+reverseWords(s));
    }

    public static String reverseWords(String s) {
      StringBuilder rev = new StringBuilder();
        int i = s.length()-1;
        while (i >= 0){
            while(i >= 0 && s.charAt(i) == ' ')
                i--;
            if(i < 0)
                break;

            int j = i;

            while(j >= 0 && s.charAt(j) != ' ')
                j--;

            rev.append(s.substring(j + 1, i + 1));

            while(j >= 0 && s.charAt(j) == ' ')
                j--;

            if(j >= 0)
                rev.append(' ');

            i = j;
        }
        return rev.toString();
    }

}
