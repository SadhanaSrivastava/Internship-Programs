package Week_3;

import java.util.Scanner;

public class Reverse_String {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String s = sc.nextLine();
        String rev = "";

        for(int i = s.length()-1; i >= 0; i--){
            rev += s.charAt(i);
        }
        System.out.println("The Reverse of "+s+" is "+rev);
    }
}
