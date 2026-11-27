package Week_4;

import java.util.HashMap;
import java.util.Scanner;

public class RansomNote {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Ransom note : ");
        String s1 = sc.nextLine();

        System.out.println("Enter the magazine : ");
        String s2 = sc.nextLine();

        System.out.println(canRansom(s1 , s2));

    }

    public  static boolean canRansom(String ransom, String magazine){
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : magazine.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : ransom.toCharArray()){
            if(!map.containsKey(ch) || map.get(ch) == 0){
                return false;
            }
            map.put(ch, map.get(ch) - 1);
        }
        return true;
    }
}
