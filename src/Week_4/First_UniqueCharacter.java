package Week_4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class First_UniqueCharacter {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String : ");
        String s = sc.nextLine();
        s = s.toLowerCase();

        firstUniChar(s);
    }

    //Time complexity: O(n)
    //Space complexity: O(n)

    public static void firstUniChar(String s){

        Map<Character , Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(int i = 0; i < s.length(); i++){
            if(map.get(s.charAt(i)) == 1){
                System.out.println("First Unique Character is : "+s.charAt(i)+", Index : "+i);
                return;
            }
        }
        System.out.println("No unique character is present");
    }
}
