package Week_3;

import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicate_Characters {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s = sc.nextLine();

        StringBuilder res = new StringBuilder();
        HashSet<Character> set = new HashSet<>();

            for(char ch : s.toCharArray()){

                if(!set.contains(ch)){
                    res.append(ch);
                    set.add(ch);
                }
            }
        System.out.println("After removing the duplicates the result string is :\n"+res);
    }
}
